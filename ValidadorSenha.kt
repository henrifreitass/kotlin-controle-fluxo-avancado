fun main() {
    val senhaCorreta = "admin123"
    var tentativa = 0
    var senhaDigitada = ""

    while (true) {
        tentativa++
        senhaDigitada = when (tentativa) {
            1 -> "1234"
            2 -> "senha"
            3 -> "admin"
            else -> "admin123"
        }

        if (senhaDigitada == senhaCorreta) {
            println("Acesso permitido.")
            break
        }

        if (tentativa > 3) {
            println("Sistema Bloqueado por Segurança")
            break
        }
    }
}
