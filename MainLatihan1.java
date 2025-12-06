import java.util.ArrayList;
import java.util.List;

class Hewan {
    void bicara() {
        System.out.println("...");
    }
}

class Anjing extends Hewan {
    @Override
    void bicara() {
        System.out.println("Guk guk!");
    }

    void ambilBola() {
        System.out.println("Anjing sedang mengambil bola...");
    }
}

class Burung extends Hewan {
    @Override
    void bicara() {
        System.out.println("Cuit cuit!");
    }
}

public class MainLatihan1 {
    public static void main(String[] args) {
        List<Hewan> daftarHewan = new ArrayList<>();
        daftarHewan.add(new Anjing());
        daftarHewan.add(new Burung());
        daftarHewan.add(new Anjing());

        for (Hewan h : daftarHewan) {
            h.bicara();

            if (h instanceof Anjing) {
                ((Anjing) h).ambilBola();
            }
            System.out.println("---");
        }
    }
}