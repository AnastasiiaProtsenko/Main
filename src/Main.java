import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите цену товара (в руб.):");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг):");
        int kg = scanner.nextInt();
        int duty = calculateCustoms(price, kg);
        System.out.println("Размер пошлины (в руб.) составит: " + (duty));

    }
    //Статический метод
    public static int calculateCustoms(int price, int kg) {
        int p1 = price / 100;
        //цену делим до копеек и отбрасываем до целых
        int p2 = kg * 100;
        //цена умножаем на вес
        //int amount = p1 + p2;
        //Складываем по формуле
        return p1 + p2;
    }
}
//Anastasiia Protsenko