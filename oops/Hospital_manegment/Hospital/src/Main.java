
public class Main {

    public static void main(String[] args) {

        Hospital h = new Hospital(15);
        h.addPatient("pan", "A+", 10, "fever");

        h.addDoctor("tap", "brain", 10);

        h.ShowPatient();
        h.showDoctors();

    }
}
