/* NIM  : 24060124140153
   Nama : Iza Yunus Andhika
   Tanggal  : 30 April 2026
*/


public class MAnabul {
    public static void main(String[] args) {

        // 3. Implementasi kelas Anjing, Kucing, dan Burung
        Anabul[] daftarAnabul = {
                new Anjing("Miki"),
                new Kucing("Mika"),
                new Burung("Miku")
        };

        for (Anabul hewan : daftarAnabul) {
            // 3. Simulasi bunyi dan gerakannya
            hewan.bersuara();
            hewan.gerak();
        }
    }
}