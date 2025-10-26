public class App {
    public static void main(String[] args) throws Exception {
        int altura = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                altura = Integer.parseInt(System.console().readLine("Introduzca la altura de la U: "));
                if (altura <= 1) {
                    System.out.println("Por favor introduzca un valor positivo mayor que 1.");
                } else
                    correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        int base = altura;
        if (altura >= 4) {
            base -= 2;
        }
        for (int i = 1; i < altura; i++) {
            System.out.print(" *");
            if (altura % 2 == 0) {
                for (int j = 0; j <= altura; j++) {
                    System.out.print(" ");
                }
            } else {
                for (int j = 0; j < altura; j++) {
                    System.out.print(" ");
                }
            }
            System.out.println("*");
        }
        System.out.print(" ");
        for (int i = 0; i < base; i++) {
            System.out.print(" *");
        }
    }
}
