import java.util.Scanner;

public class soal1uts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double gajipokok, tunjangantransport, tunjanganmakan, biayakesehatan, totalgajipokok;
        System.out.print("gajipokok: ");
        gajipokok = sc.nextDouble();
        System.out.print("tunjangantrasport: ");
        tunjangantransport = sc.nextDouble();
        System.out.print("tunjanganmakan: ");
        tunjanganmakan = sc.nextDouble();
        System.out.print("biayakesehatan: ");
        biayakesehatan = sc.nextDouble();

        gajipokok = biayakesehatan - 0.10;
        totalgajipokok = gajipokok + tunjangantransport + tunjanganmakan;
        System.out.println("\nGajipokok :" + gajipokok + "\nTotalgajipokok :" + totalgajipokok);

    }
}
