import java.util.Scanner;

class LargestElement {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int value = 1;
        int largest = 0;


        while ((value != 0)&& (scanner.hasNextInt())){
            value = scanner.nextInt();
            if (value > largest){
                largest = value;
            }

        }
        System.out.println(largest);

    }
}
