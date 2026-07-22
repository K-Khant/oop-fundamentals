public class TestStock {
    public static void main(String[] args) {
        Stock stock = new Stock("ORCL", "Oracle Corporation");

        stock.setPrevious(34.5);
        stock.setCurrent(34.35);
        System.out.println("Previous Closing Price: "+stock.getPrevious());
        System.out.println("Current Price: "+stock.getCurrent());
        System.out.println("Price Change: " + stock.getChangePercent());

    }
}
