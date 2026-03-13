package main.kotlin

data class Produto(
    var id: Int = 0, // Agora possui valor padrão para quando o banco auto-gerar e for omitido no construtor
    var nome: String,
    var preco: Double? 
)

