package hotel.main;

import java.util.Scanner;
import hotel.model.*;
import hotel.factory.RoomFactory;
import hotel.strategy.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // HEADER
        System.out.println("=======================================");
        System.out.println("     SISTEM BOOKING HOTEL (UTS PBO2)   ");
        System.out.println("=======================================");
        System.out.println("Nama  : Yogi Supriyadi");
        System.out.println("NIM   : 24552011248");
        System.out.println("Kelas : TIF RP 24E CNS");
        System.out.println("=======================================\n");

        // PILIH KAMAR
        System.out.println(">>> PILIH JENIS KAMAR <<<");
        System.out.println("[1] Standard  - Rp 300.000");
        System.out.println("[2] Deluxe    - Rp 500.000");
        System.out.println("[3] Suite     - Rp 800.000");
        System.out.print("Masukkan pilihan: ");
        String jenis = input.nextLine();

        Room room = RoomFactory.createRoom(jenis);

        if (room == null) {
            System.out.println("\n❌ Pilihan kamar tidak valid!");
            return;
        }

        double harga = room.getPrice();

        System.out.println("\n---------------------------------------");
        System.out.println("✔ Kamar berhasil dipilih");
        System.out.println("Harga kamar : Rp " + harga);
        System.out.println("---------------------------------------\n");

        // PILIH PEMBAYARAN
        System.out.println(">>> PILIH METODE PEMBAYARAN <<<");
        System.out.println("[1] Cash");
        System.out.println("[2] Transfer");
        System.out.println("[3] E-Wallet");
        System.out.print("Masukkan pilihan: ");
        String metode = input.nextLine();

        PaymentStrategy payment;

        switch (metode) {
            case "1":
                payment = new CashPayment();
                break;
            case "2":
                payment = new TransferPayment();
                break;
            case "3":
                payment = new EWalletPayment();
                break;
            default:
                System.out.println("\n❌ Metode pembayaran tidak valid!");
                return;
        }

        System.out.println("\n=======================================");
        System.out.println("         PROSES PEMBAYARAN");
        System.out.println("=======================================");

        payment.pay(harga);

        System.out.println("=======================================");
        System.out.println("   ✔ BOOKING BERHASIL! TERIMA KASIH");
        System.out.println("=======================================");
    }
}