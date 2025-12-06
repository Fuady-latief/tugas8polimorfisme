import java.util.ArrayList;
import java.util.List;

abstract class Bentuk {
    abstract double hitungLuas();
}

class Lingkaran extends Bentuk {
    double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    double hitungLuas() {
        return Math.PI * jariJari * jariJari;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    double hitungLuas() {
        return panjang * lebar;
    }
}

public class MainLatihan2 {
    public static void main(String[] args) {
        List<Bentuk> daftarBentuk = new ArrayList<>();
        daftarBentuk.add(new Lingkaran(10));
        daftarBentuk.add(new PersegiPanjang(5, 4));

        double totalLuas = 0;
        for (Bentuk b : daftarBentuk) {
            System.out.println("Luas: " + b.hitungLuas());
            totalLuas += b.hitungLuas();
        }

        System.out.println("Total Luas: " + totalLuas);
    }
}