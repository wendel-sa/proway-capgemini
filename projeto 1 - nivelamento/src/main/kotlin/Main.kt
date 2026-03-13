package main.kotlin

import java.util.Scanner

/**
CRUD: CRud simples para cadastro de produto com persistenmcia de dados via arquivo
**/

fun main() {
    val scanner = Scanner(System.`in`)
    val gerenciador = GerenciadorProdutos()
    var executando = true

    while (executando) {
        println("\n=== Sistema de Gestão de Produtos ===")
        println("1. A) Cadastrar (ID Automático)")
        println("2. B) Listar")
        println("3. C) Pesquisar")
        println("4. D) Alterar")
        println("5. E) Remover")
        println("0. F) Finalizar")
        print("Escolha uma opção: ")

        val opcao = scanner.nextLine()

        when (opcao) {
            "1" -> {
                print("Digite o nome: ")
                val nome = scanner.nextLine()

                print("Digite o preço (ou deixe em branco para simular falha de preço/null safety): ")
                val precoStr = scanner.nextLine()
                val preco = if (precoStr.isBlank()) null else precoStr.toDoubleOrNull()

                // O ID = 0 será ignorado pelo GerenciadorProdutos que vai gerar um novo
                gerenciador.cadastrar(Produto(nome = nome, preco = preco))
            }
            "2" -> {
                gerenciador.listar()
            }
            "3" -> {
                print("Digite o ID para pesquisar: ")
                val id = scanner.nextLine().toIntOrNull() ?: -1
                val produto = gerenciador.pesquisar(id)
                
                val nomeSeguro = produto?.nome ?: "Desconhecido"
                
                if (produto != null) {
                    val precoSeguro = produto.preco ?: 0.0
                    println(">> Produto Encontrado: ID: ${produto.id}, Nome: $nomeSeguro, Preço: R$ $precoSeguro")
                } else {
                    println(">> Produto não encontrado no arquivo CSV!")
                }
            }
            "4" -> {
                print("Digite o ID do produto que deseja alterar: ")
                val id = scanner.nextLine().toIntOrNull() ?: -1
                
                print("Digite o novo nome (ou aperte Enter para não mudar): ")
                val novoNome = scanner.nextLine()
                
                print("Digite o novo preço (ou aperte Enter para não mudar): ")
                val novoPrecoStr = scanner.nextLine()
                val novoPreco = novoPrecoStr.toDoubleOrNull()

                if (!gerenciador.alterar(id, novoNome, novoPreco)) {
                    println("Falha ao alterar o produto.")
                }
            }
            "5" -> {
                print("Digite o ID do produto para remover: ")
                val id = scanner.nextLine().toIntOrNull() ?: -1
                gerenciador.remover(id)
            }
            "0" -> {
                println("Finalizando o sistema... Até logo!")
                executando = false
            }
            else -> {
                println("Opção inválida. Tente novamente.")
            }
        }
    }
}
