import java.util.ArrayList;

public class exercicio02 {
    public static void main(String[] args) {
        ArrayList<String> carros = new ArrayList<>();

        carros.add("Santana");
        carros.add("Bassline");
        carros.add("Camaro");
        try {
            System.out.println("Modelo: " + carros.get(5));
        } catch (IndexOutOfBoundsException erro) {
            System.out.println("Modelos insuficientes, adicione mais modelos de carros para mostrar");
        }
    }
}