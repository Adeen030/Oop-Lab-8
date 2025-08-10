import java.util.Scanner;
abstract class Convert{
    protected double val1;
    protected double val2;

    public Convert(double val1) {
        this.val1 = val1;
        this.val2 = 0;
    }

    abstract double compute();

    
}

class LtoG extends Convert{

    public LtoG() {
        super(0);
    }
    
    @Override
    double compute(){
        this.val2 = this.val1 * 0.26;
        return val2;
    }
}

class FtoC extends Convert{

    public FtoC() {
        super(0);
    }

    @Override
    double compute(){
        this.val2 = (this.val1 - 32) * 5/9.0;
        return val2;
    }
}

class FtoM extends Convert{

    public FtoM() {
        super(0);
    }

    @Override
    double compute(){
        this.val2 = this.val1 * 0.308;
        return val2;
    }
    
}

public class GradedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LtoG c1 = new LtoG();
        System.out.println("Enter Value in Litres : ");
        double litres = sc.nextDouble();
        c1.val1 = litres;

        FtoC c2 = new FtoC();

        System.out.println("Enter Temperature in Fahrenheit : ");
        double fahren = sc.nextDouble();
        c2.val1 = fahren;

        FtoM c3 = new FtoM();
        System.out.println("Enter Length in Feet : ");
        double feet = sc.nextDouble();
        c3.val1 = feet;

        Convert [] conversions = new Convert[3];

        conversions[0] = c1;
        conversions[1] = c2;
        conversions[2] = c3;

        System.out.println("Litres to Galon Conversion : " + conversions[0].compute() + " Galons");

        System.out.println("Fahrenheit to Celsius Conversion : " + conversions[1].compute() + " Celsius");

        System.out.println("Feet To Meter Conversions : " + conversions[2].compute() + " Meters");
    }
}
