import java.io.*;
import java.util.*;

public class Lab1 {
    public static void main(String[] args) {
        // 1
        try {
            File store = new File("store.txt");
            FileWriter fwStore = new FileWriter("store.txt");
            String[] stores = new String[]{"Best Buy", "Walmart", "Ross", "Vons", "Target"};
            String[] streets = new String[]{"first St", "second St", "third St", "fourth St", "Main St"};
            for(int i = 0; i < 100; i++) {
                int storesInd = new Random().nextInt(stores.length);
                int streetsInd = new Random().nextInt(streets.length);
                String full = "" + Integer.toString(i) + ", " + stores[storesInd] + ", " + Integer.toString(new Random().nextInt(10000)) + " " + streets[streetsInd] + ", 93407, CA ";
                for(int j = 0; j < 3; j++) {
                    if(j < 2) {
                        full += Integer.toString(new Random().nextInt(1000));
                    }else{
                        full += Integer.toString(new Random().nextInt(10000));
                    }
                    if(j != 2) {
                        full += "-";
                    }
                }
                full += "\n";
                fwStore.write(full);
            }
            fwStore.close();

            // 2
            File customer = new File("customers.txt");
            FileWriter fwcustomer = new FileWriter("customers.txt");
            String[] names = new String[]{"Matteo", "Ross", "John", "Ricky", "Council", "Getty", "River", "Jim", "Herbert", "Jake"};
            Random random = new Random();
            for(int i = 0; i < 1000; i++) {
                int fn = random.nextInt(names.length);
                int ln = random.nextInt(names.length);
                String full = Integer.toString(i) + ", " + names[fn] + " " + names[ln] + ", " + Integer.toString(random.nextInt(2023)) + "/" + Integer.toString(random.nextInt(12)) + "/" + Integer.toString(random.nextInt(12)) + ", " + Integer.toString(random.nextInt(10000)) + " " + streets[random.nextInt(streets.length)] + ", SLO " + Integer.toString(random.nextInt(100000)) + ", CA " + Integer.toString(random.nextInt(1000)) + "-" + Integer.toString(random.nextInt(1000)) + "-" + Integer.toString(random.nextInt(10000));
                fwcustomer.write(full + "\n");
            }

            // 3 Sales.txt
            File sales = new File("sales.txt");
            FileWriter fwSales = new FileWriter("sales.txt");
            for(int i = 0; i < 2000; i++) {
                int storeID = random.nextInt(100);
                int customerID = random.nextInt(100);
                int y = random.nextInt(25) + 2000;
                String m = Integer.toString(random.nextInt(13));
                String d = Integer.toString(random.nextInt(29));
                int hr = random.nextInt(24);
                String min = Integer.toString(random.nextInt(60));
                String sec = Integer.toString(random.nextInt(60));
                if(Integer.parseInt(min) < 10) {
                    min = "0"+min;
                }
                if(Integer.parseInt(sec) < 10) {
                    sec = "0"+sec;
                }
                if(Integer.parseInt(m) < 10) {
                    m = "0"+m;
                }
                if(Integer.parseInt(d) < 10) {
                    d = "0"+d;
                }
                String full = Integer.toString(i) + ", " + Integer.toString(y) + "/" + m + "/" + d + ", " + Integer.toString(hr) + ":" + min + ":" + sec + ", " + Integer.toString(storeID) + ", " + Integer.toString(customerID);
                fwSales.write(full + "\n");
            }
            fwSales.close();

            // 4 Product
            File product = new File("product.txt");
            FileWriter fwProduct = new FileWriter("product.txt");
            String[] products = new String[]{"xbox", "weights", "chicken", "fitbit", "macbook", "fan", "t shirt", "pc", "chair"};
            for(int i = 0; i < 100; i++) {
                String productName = products[random.nextInt(products.length)];
                double price = random.nextDouble()*10000;
                price = Math.round(price*100.0)/100.0;
                String full = Integer.toString(i) + ", " + productName + ", " + Double.toString(price);
                fwProduct.write(full + "\n");
            }
            fwProduct.close();

            // 5 LineItem
            File lineItem = new File("lineItem.txt");
            FileWriter fwLineItem = new FileWriter("lineItem.txt");
            for(int i = 0; i < 4000; i++) {
                int salesID = random.nextInt(2000);
                int productID = random.nextInt(100);
                int quantity = random.nextInt(1000);
                String full = Integer.toString(i) + ", " + Integer.toString(salesID) + ", " + Integer.toString(productID) + ", " +
                        Integer.toString(quantity);
                fwLineItem.write(full + "\n");
            }
            fwLineItem.close();
        }catch(IOException e) {

        }

    }
}
