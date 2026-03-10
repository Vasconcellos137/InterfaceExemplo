import java.util.Scanner;

public class App {                                           //Tá confuso a parte de qual é qual...
    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        Poligono p1;

        System.out.println("Valor lados:");
        p1 = new Quadrado(LER.nextInt());


        System.out.println("Press 1 - Área");
        System.out.println("Press 2 - Perimetro");

        int ao = LER.nextInt();
        switch (ao) {
            case 1:
                System.out.println("Área:" + p1.calcularArea());
                break;

            case 2:
                System.out.println("Perimetro:" + p1.calcularPerimetro());
                break;

            case 0:
                break;

            default:
                break;
        }

    }
}
