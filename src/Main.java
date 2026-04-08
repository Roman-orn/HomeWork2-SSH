public class Main {

    static final double CONV = 1.60934;

    static void main(String[] args){
        System.out.println("App length converter");

        double km = 5;

        double resMil = convertKmToMiles(km);
        System.out.printf("%.2f kilometers equal %.2f miles", km, resMil);
    }

    static double convertKmToMiles(double km){
        return km / CONV;
    }
}
