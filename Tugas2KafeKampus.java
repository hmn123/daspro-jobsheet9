import java.util.Scanner;

public class Tugas2KafeKampus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {"Nasi goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};
        
        System.out.println("== DAFTAR MENU KAFE KAMPUS ==");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp " + harga[i]);

        }

        System.out.println();
        System.out.println("Masukan nama menu yang ingin dicari: ");
        String cari = input.nextLine();

        boolean ditemukan = false;
        for (int i = 0; i < menu.length; i++){
            if (menu[i].equalsIgnoreCase(cari)) {
                System.out.println("Menu " + menu[i] + " tersedia, harganya Rp " + harga[i]);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Menu " + cari + " tidak tersedia.");
        }

        System.out.println();
        System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        int jumlah = input.nextInt();
        input.nextLine();

        String[] pesanan = new String[jumlah];
        int[] hargaPesanan = new int[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {
            int index = -1;

            while (index == -1) {
                System.out.println("Pesanan ke-" + (i + 1) + ":");
                String nama = input.nextLine();

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(nama)) {
                        index = j;
                        break;
                    }
                }
                if (index == -1) {
                    System.out.println("Menu tidak tersedia, silahkan input lagi.");
                }
            }

            pesanan[i] = menu[index];
            hargaPesanan[i] = harga[index];
            total += harga[index];
        }

        System.out.println();
        System.out.println("== DAFTAR PESANAN ==");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.println((i + 1) + ". " + pesanan[i] + " - Rp " + hargaPesanan[i]);
        }
        System.out.println("total biaya: Rp " + total);
        input.close();
    }
}
