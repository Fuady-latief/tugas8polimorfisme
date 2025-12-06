class Induk {
    void fungsi(Number n) {
        System.out.println("Induk fungsi(Number) dipanggil");
    }
}

class Anak extends Induk {
    void fungsi(Integer i) {
        System.out.println("Anak fungsi(Integer) dipanggil");
    }
}

public class MainLatihan4 {
    public static void main(String[] args) {
        Induk obj = new Anak();

        obj.fungsi(10); 
    }
}