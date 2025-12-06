import java.util.ArrayList;
import java.util.List;

interface DapatDibayar {
    double bayar();
}

class Karyawan implements DapatDibayar {
    double gajiTetap;

    Karyawan(double gajiTetap) {
        this.gajiTetap = gajiTetap;
    }

    @Override
    public double bayar() {
        return gajiTetap;
    }
}

class Kontraktor implements DapatDibayar {
    double upahPerJam;
    int jamKerja;

    Kontraktor(double upahPerJam, int jamKerja) {
        this.upahPerJam = upahPerJam;
        this.jamKerja = jamKerja;
    }

    @Override
    public double bayar() {
        return upahPerJam * jamKerja;
    }
}

public class MainLatihan3 {
    public static void main(String[] args) {
        List<DapatDibayar> daftarGaji = new ArrayList<>();
        daftarGaji.add(new Karyawan(5000000));
        daftarGaji.add(new Kontraktor(100000, 40));

        double totalPembayaran = 0;
        for (DapatDibayar d : daftarGaji) {
            System.out.println("Bayaran: Rp" + d.bayar());
            totalPembayaran += d.bayar();
        }

        System.out.println("Total Pengeluaran: Rp" + totalPembayaran);
    }
}