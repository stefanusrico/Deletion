import java.util.Arrays;

public class ArrayDeletion {
    public static void main(String[] args) {
        // 1. Inisialisasi array awal
        int[] angka = {10, 20, 30, 40, 50};
        System.out.println("Array awal          : " + Arrays.toString(angka));

        // 2. Tentukan indeks yang akan dihapus (misal: indeks ke-2, yaitu angka 30)
        int indexYangDihapus = 2;

        // Validasi agar indeks tidak di luar batas array
        if (indexYangDihapus >= 0 && indexYangDihapus < angka.length) {

            // 3. Proses pergeseran elemen ke kiri untuk mengisi posisi kosong
            for (int i = indexYangDihapus; i < angka.length - 1; i++) {
                angka[i] = angka[i + 1];
            }

            // 4. Mengosongkan elemen terakhir (di-set ke 0) karena array sudah bergeser
            angka[angka.length - 1] = 0;

            System.out.println("Setelah penghapusan : " + Arrays.toString(angka));

        } else {
            System.out.println("Indeks tidak valid!");
        }
    }
}