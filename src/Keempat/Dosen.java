/* NIM  : 24060124140153
   Nama : Iza Yunus Andhika
   Tanggal  : 30 April 2026
*/


public class Dosen extends CivitasAkademika {
    private String nip;

    public Dosen(String nama, String nip) {
        super(nama);
        this.nip = nip;
    }

    public void setNIP(String nip) {
        this.nip = nip;
    }

    @Override
    public String getNomor() {
        return this.nip;
    }
}