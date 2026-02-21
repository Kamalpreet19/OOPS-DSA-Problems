import java.util.*;
class StockPortfolio  {
   Stock[] stocks;

   StockPortfolio(Stock[] stocks){
       this.stocks=stocks;
   }

   void printReport(){
       double totalValue=0;

       for(int i=0;i<stocks.length;i++){
           double value=stocks[i].getStockValue();

           System.out.println("Stock Name: " + stocks[i].shareName);
           System.out.println("Number of Shares: " + stocks[i].numOfShare);
           System.out.println("Share Price: " + stocks[i].sharePrice);
           System.out.println("Total Value: " + value);
           System.out.println("-------------------------");

           totalValue+=value;

       }

       System.out.print("total value : " + totalValue);
   }

   public static void main(String args[]) {
       Scanner sc = new Scanner(System.in);

       System.out.print("enter number of stocks:");
       int n=sc.nextInt();

       Stock[] stocks = new Stock[n];

       sc.nextLine();

       for (int i = 0; i < n; i++) {

           System.out.println("\nEnter details for Stock " + (i + 1));

           System.out.print("Enter share name:");
           String shareName = sc.nextLine();


           System.out.print("Enter number of share:");
           int numOfShare = sc.nextInt();

           System.out.print("Enter share price:");
           double sharePrice = sc.nextDouble();

           sc.nextLine();

           stocks[i]=new Stock(shareName, numOfShare, sharePrice);
       }

       StockPortfolio sp=new StockPortfolio(stocks);
       sp.printReport();

   }
}
