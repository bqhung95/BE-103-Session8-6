import java.text.DecimalFormat;
import java.util.Scanner;

public class Product {

    DecimalFormat df = new DecimalFormat("#,###");

    private int id;
    private String name;
    private double price;

    static  int AUTO_ID = 1;
    final String WAREHOUSE_CODE = "KHO-01";


    public Product() {
        this.id = AUTO_ID++;
        this.name = name;
        this.price = price;
    }

    public Product(String name, double price) {
        this.id = AUTO_ID++;
        this.name = name;
        this.price = price;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Nhập Tên sản phẩm: ");
            String nameRegex = sc.nextLine();
            if(nameRegex.matches("[\\p{L}\\p{M} ]+")){
                this.name = nameRegex;
                break;
            } else{
                System.out.println("Tên sản phẩm không hợp lệ, chỉ được nhập chữ");
            }

        }
        while(true) {
            System.out.println("Nhập giá sản phẩm");
            String priceRegex = sc.nextLine();
            if(priceRegex.matches("[0-9]{4,}")){
                this.price = Double.parseDouble(priceRegex);
                break;
            }else {
                System.out.println("Giá nhập phải là số, mời nhập lại");
            }
        }
    }

    public void print(){
        System.out.printf("%-10s %-20s %-10s %-10s\n", id, name, df.format(price), WAREHOUSE_CODE);
    }


    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
