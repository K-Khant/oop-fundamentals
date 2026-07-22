package LAB1;

public class Two {
    public static void main(String[] args) {

        int totalAmount = 1000000;
        long total = 0;
        long dailyAmount = 1;
        int day = 1;

        while (total < totalAmount) {
            total += dailyAmount;
            System.out.println(" day " + day + " Vader total saving " + total);
            dailyAmount *= 2;
            day++;
        }

        System.out.println("Number of days is " + (day - 1) + " days.");

}
}
