package main.kotlin

import java.io.File

class GerenciadorProdutos {
    
    // Caminho para o arquivo CSV
    private val arquivoCsv = File("produtos.csv")

    init {
        // Inicializa o arquivo e cabeçalho se não existir
        if (!arquivoCsv.exists()) {
            arquivoCsv.writeText("id;nome;preco\n")
        }
    }

    private fun lerProdutos(): MutableList<Produto> {
        val produtos = mutableListOf<Produto>()
        if (arquivoCsv.exists()) {
            val linhas = arquivoCsv.readLines()
            if (linhas.size > 1) { // Pula o cabeçalho
                for (i in 1 until linhas.size) {
                    val linha = linhas[i]
                    if (linha.isNotBlank()) {
                        val partes = linha.split(";")
                        if (partes.size == 3) {
                            val id = partes[0].toIntOrNull() ?: 0
                            val nome = partes[1]
                            val preco = if (partes[2] == "null") null else partes[2].toDoubleOrNull()
                            produtos.add(Produto(id, nome, preco))
                        }
                    }
                }
            }
        }
        return produtos
    }

    private fun salvarProdutos(produtos: List<Produto>) {
        val linhas = mutableListOf("id;nome;preco")
        for (p in produtos) {
            linhas.add("${p.id};${p.nome};${p.preco}")
        }
        arquivoCsv.writeText(linhas.joinToString("\n") + "\n")
    }

    fun cadastrar(produto: Produto): Boolean {
        if (produto.nome.isBlank()) {
            println("Erro: O nome do produto não pode ser vazio.")
            return false
        }
        
        val precoParaValidar = produto.preco ?: 0.0
        if (precoParaValidar <= 0.0) { 
            println("Erro: O preço deve ser maior que zero.")
            return false
        }
        
        val produtos = lerProdutos()
        val proximoId = if (produtos.isEmpty()) 1 else (produtos.maxOfOrNull { it.id } ?: 0) + 1
        produto.id = proximoId
        produtos.add(produto)
        
        salvarProdutos(produtos)
        
        println("Produto '${produto.nome}' cadastrado com sucesso! ID gerado automaticamente: $proximoId")
        return true
    }

    fun listar() {
        val produtos = lerProdutos()
        if (produtos.isEmpty()) {
            println("Nenhum produto cadastrado.")
            return
        }
        
        println("--- Lista de Produtos ---")
        for (p in produtos) {
            val precoExibicao = p.preco ?: 0.0
            println("ID: ${p.id} | Nome: ${p.nome} | Preço: R$ $precoExibicao")
        }
    }

    fun pesquisar(id: Int): Produto? {
        val produtos = lerProdutos()
        return produtos.find { it.id == id }
    }

    fun alterar(id: Int, novoNome: String, novoPreco: Double?): Boolean {
        val produtos = lerProdutos()
        val produtoAtual = produtos.find { it.id == id }
        
        if (produtoAtual == null) {
            println("Erro: Produto não encontrado para alteração.")
            return false
        }
        
        if (novoNome.isNotBlank()) {
            produtoAtual.nome = novoNome
        }
        if (novoPreco != null && novoPreco > 0) {
            produtoAtual.preco = novoPreco
        }

        salvarProdutos(produtos)
        println("Produto atualizado com sucesso no arquivo!")
        return true
    }

    fun remover(id: Int): Boolean {
        val produtos = lerProdutos()
        val produtoAtual = produtos.find { it.id == id }
        
        if (produtoAtual != null) {
            produtos.remove(produtoAtual)
            salvarProdutos(produtos)
            println("Produto removido com sucesso!")
            return true
        }
        
        println("Erro: Produto não encontrado para remoção.")
        return false
    }
}
