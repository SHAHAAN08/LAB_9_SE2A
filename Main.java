public class Main {

    public static void main(String[] args) {

        Transport[] vehicles = {
            new Bus(),
            new Rickshaw(),
            new Train()
        };

        for (Transport t : vehicles) {
            t.showFare();
        }
    }
}