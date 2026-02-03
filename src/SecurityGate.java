import javax.xml.transform.stream.StreamSource;

public class SecurityGate {
    public static void main(String args[]) {
        //1.variable Declaration and Initialisation
        String passengerName="Amelia Barner";
        int passengerAge=26;
        double passengerBaggageWeight=18.5;
        boolean passengerHasBoardingPass=true;
        char gender='F';

        //Lets do the processing
        System.out.prinltn("Processing passenger: "+passengerName);
        System.out.println("age: "+passengerAge);
        System.out.println("gender: "+gender);
        System.out.println("passenger: "+passengerName+"is allowed to board the plane: "+passengerHasBoardingPass);

    }
}
