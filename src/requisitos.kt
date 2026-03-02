data class requisitos(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

fun main (){

    val listaDeRegras = listOf(

        requisitos ("Mínimo de 5 caracteres") { it.length >= 5 },

        requisitos ("A senha deve conter pelo menos uma letra MAIÚSCULA.") {
            it.any { c -> c.isUpperCase() }
        },

        requisitos("A senha deve conter pelo menos um número.") {
            it.any { c -> c.isDigit() }
        },

        requisitos("A senha deve conter a palavra 'Sandero-RS'.") {
            it.contains("Sandero-RS", ignoreCase = true)
        },

        requisitos("A senha deve conter o ano do Sandero-RS (2016).") {
            it.contains("2016")
        },

        requisitos("A senha deve conter o peso do Sandero-RS (1.161).") {
            it.contains("1.161")
        },

        requisitos("A senha deve conter pelo menos um emoji.") {
            it.any { c -> c.code > 10000 }

        }
    )

    var senhaAprovada = false

    do {

        println("\nDigite sua senha:")
        val entrada = readLine() ?: ""

        var erroEncontrado: String? = null

        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ ERRO: $erroEncontrado")
        } else {
            println("✅ SUCESSO! Senha aceita.")
            senhaAprovada = true
        }

    } while (!senhaAprovada)
}