package pt.ul.fc.coracaonaotemidade.parte1;

/** Funções do módulo parte1. */
public class EUmaVerdade {

    public static void eUmaVerdade() {
        // Por defeito modoRapido = false (modo lento), pensado so para depurar. Para
        // correr a serio, chamar com modoRapido = true...
        eUmaVerdade(true);
    }

    public static void eUmaVerdade(boolean modoRapido) {
        System.out.println("É uma verdade");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void coracaoQueAmaNaoTemIdade() {
        System.out.println("Coração que ama não tem idade");
    }

    public static void porIssoVemSabeBem() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Por isso vem, sabe bem");
        formigueiroQueAGenteTem();
        aFluirFazSentir();
    }

    public static void formigueiroQueAGenteTem() {
        System.out.println("Formigueiro que a gente tem");
    }

    public static void aFluirFazSentir() {
        System.out.println("A fluir faz sentir");
        umCalorNoCorpoASubir();
        eEstaNoite();
    }

    public static void umCalorNoCorpoASubir() {
        System.out.println("Um calor no corpo a subir");
    }

    public static void eEstaNoite() {
        System.out.println("E esta noite");
    }

    public static void vouBeijarVouCantar() {
        System.out.println("Vou beijar, vou cantar");
    }
}
