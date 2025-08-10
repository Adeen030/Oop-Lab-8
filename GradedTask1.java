import java.util.Scanner;
class Package{
    protected String senderName;
    protected String senderAddress;
    protected String recName;
    protected String recAddress;
    protected double  weightPerOunce;
    protected double  costPerOunce;

    public Package(String senderName, String senderAddress, String recName, String recAddress, double  weightPerOunce, double  costPerOunce) {
        this.senderName = senderName;
        this.senderAddress = senderAddress;
        this.recName = recName;
        this.recAddress = recAddress;
        this.weightPerOunce = check(weightPerOunce);
        this.costPerOunce = check(costPerOunce);
    }

    double check(double  w){
        if(w > 0){
            return w;
        }
        else{
            return 1;
        }
    }

    double calcCost(){
        return this.weightPerOunce * this.costPerOunce;
    }
    
    void display(){
        System.out.println("Sender Name : " + this.senderName);
        System.out.println("Sender Address : " + this.senderAddress);
        System.out.println("Recipient Name : " + this.recName);
        System.out.println("Recipient Address : " + this.recAddress);
        System.out.println("Weight Per Ounce : " + this.weightPerOunce + " Ounces");
        System.out.println("Cost Per Ounce : Rs." + this.costPerOunce);
    }
}

class TwoDayPackage extends Package{
    private double flatFee;

    public TwoDayPackage(double flatFee, String senderName, String senderAddress, String recName, String recAddress, double weightPerOunce, double costPerOunce) {
        super(senderName, senderAddress, recName, recAddress, weightPerOunce, costPerOunce);
        this.flatFee = flatFee;
    }

    @Override
    double calcCost(){
        return this.flatFee + super.calcCost();
    }

    @Override
    void display(){
        super.display();

        System.out.println("Flat Fee : " + this.flatFee);
    }
}

class OverNightPackage extends Package{
    private double additionalFee;

    public OverNightPackage(double additionalFee, String senderName, String senderAddress, String recName, String recAddress, double weightPerOunce, double costPerOunce) {
        super(senderName, senderAddress, recName, recAddress, weightPerOunce, costPerOunce);
        this.additionalFee = additionalFee;
    }

    @Override
    double calcCost(){
        return this.additionalFee + super.calcCost();
    }

    @Override
    void display(){
        super.display();

        System.out.println("Additional Fee : " + this.additionalFee);
    }
}


public class GradedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Two Day Package Details : ");
        System.out.println("Enter Sender Name : ");
        String senName = sc.nextLine();

        System.out.println("Enter Sender Address : ");
        String senAddress = sc.nextLine();

        System.out.println("Enter Recipient Name : ");
        String recName = sc.nextLine();

        System.out.println("Enter Recipient Address : ");
        String recAddress = sc.nextLine();

        System.out.println("Enter weight per Ounce : ");
        double weight = sc.nextDouble();

        System.out.println("Enter cost per Ounce : ");
        double cost = sc.nextDouble();

        System.out.println("Enter Flat Fee : ");
        double fee = sc.nextDouble();
        sc.nextLine();

        TwoDayPackage p1 = new TwoDayPackage(fee, senName, senAddress, recName, recAddress, weight, cost);
        p1.display();
        System.out.println("Cost is : " + p1.calcCost());

        System.out.println("Over Night Package Details : ");

        System.out.println("Enter Sender Name : ");
        senName = sc.nextLine();

        System.out.println("Enter Sender Address : ");
        senAddress = sc.nextLine();

        System.out.println("Enter Recipient Name : ");
        recName = sc.nextLine();

        System.out.println("Enter Recipient Address : ");
        recAddress = sc.nextLine();

        System.out.println("Enter weight per Ounce : ");
        weight = sc.nextDouble();

        System.out.println("Enter cost per Ounce : ");
        cost = sc.nextDouble();

        System.out.println("Enter Additional Fee : ");
        double addFee = sc.nextDouble();

        OverNightPackage p2 = new OverNightPackage(addFee, senName, senAddress, recName, recAddress, weight, cost);
        p2.display();
        System.out.println("Cost is : " + p2.calcCost());

        System.out.println("Using PolyMorphism : ");

        Package [] packages = new Package[2];
        packages[0] = p1;
        packages[1] = p2;

        System.out.println("Cost of p1 is : " + packages[0].calcCost());

        System.out.println("Cost of p2 is : " + packages[1].calcCost());
    
    }
}
