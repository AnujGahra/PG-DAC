class CompoundInterestWithFrequency {
    public static void main(String[] args) {
        System.out.println("Calculate Compound Interest with compounding frequency.");

        if (args.length < 4) {
            System.out.println("Please provide Principal, Rate, Time, and Compounding Frequency as command-line arguments.");
            return;
        }

        double principal = Double.parseDouble(args[0]);
        double rate = Double.parseDouble(args[1]);  // in percentage
        double time = Double.parseDouble(args[2]);  // in years
        int n = Integer.parseInt(args[3]);          // compounding frequency per year

        double amount = principal * Math.pow((1 + (rate / 100) / n), n * time);
        double ci = amount - principal;

        System.out.println("The Compound Interest is: " + ci);
        System.out.println("The Total Amount is: " + amount);
    }
}
