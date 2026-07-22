public class Stock {
    //data
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;

    //constructer
    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
        this.previousClosingPrice = 0;
        this.currentPrice = 0;
    }

    //getter
    public double getPrevious() {
        return previousClosingPrice;
    }

    public double getCurrent() {
        return currentPrice;
    }

    //setters
    public void setPrevious(double previousClosingPrice) {
        this.previousClosingPrice = previousClosingPrice;
    }

    public void setCurrent(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public double getChangePercent() {
        double percent = (currentPrice - previousClosingPrice) / previousClosingPrice * 100;
        return percent;
    }
}
