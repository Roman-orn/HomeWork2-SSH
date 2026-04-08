public class Main {

    static final double CONV = 1.60934;

    static void main(String[] args){
        System.out.println("App length converter");

        double km = 5;
        double mil = 10;
        double resMil = convertKmToMiles(km);
        System.out.printf("%.2f kilometers equal %.2f miles\n", km, resMil);
        double resKm = convertMilesToKm(mil);
        System.out.printf("%.2f miles equal %.2f kilometers\n", mil, resKm);
    }

    static double convertKmToMiles(double km){
        return km / CONV;
    }

    static double convertMilesToKm(double mil){
        return mil * CONV;
    }
}
