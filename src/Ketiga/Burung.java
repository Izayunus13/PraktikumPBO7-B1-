/* NIM  : 24060124140153
   Nama : Iza Yunus Andhika
   Tanggal  : 30 April 2026
*/


// 3. Realisasi subkelas Burung
public class Burung extends Anabul {
    public Burung(String nama) {
        super(nama);
    }

    @Override
    public void gerak() {
        System.out.println("terbang");
    }

    @Override
    public void bersuara() {
        System.out.println("cuit");
    }
}