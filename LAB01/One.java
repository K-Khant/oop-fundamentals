package LAB1;

public class One {
    public static void main(String[] args) {

        int totalDays = 30;
        long dailyAmount = 1;
        long total = 0;

        for (int day = 0; day < totalDays; day++) {
            total += dailyAmount;
            System.out.println("day " + day + " deposit " + dailyAmount + " total is " + total);
            dailyAmount *= 2;
        }
    }
}
