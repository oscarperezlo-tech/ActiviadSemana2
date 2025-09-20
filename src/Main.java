import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        nums.add(60);

        int suma = 0;
        for (int num : nums) {
            suma += num;
        }
        System.out.println("La suma de los num es: " + suma);


        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Carlos");
        nombres.add("Marta");


        System.out.println("\n nombres:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }


        System.out.println("\nnombres:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }


        System.out.println("\nnombres:");
        int i = 0;
        while (i < nombres.size()) {
            System.out.println(nombres.get(i));
            i++;
        }
    }
}
