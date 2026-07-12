import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    static Product[] p = new Product[100];
    static int CountP = 0;

    public static void main(String[] args) {
        int choice = -1;

        do{
            ShowMenu();
            System.out.println("Nhập lựa chọn của bạn: ");
            try{
                choice = Integer.parseInt(input.nextLine());
            }catch(Exception e){
                System.out.println("Bạn đã nhập sai. Yêu cầu nhập lại!!!");
            }

            switch (choice){
                case 1:
                    AddProduct();
                break;
                case 2:
                    ShowAllProducts();
                break;
                case 3:
                    findProductByPriceRange();
                break;
                case 4:
                    TotalAddedProducts();
                break;
                case 0:
                    System.out.println("Thoát chương trình!!!!");
                    System.exit(0);
                default:
                    System.out.println("Mời nhập lựa chọn từ 0-4");
            }
        }while(true);
    }
    private static void ShowMenu(){
        System.out.println("========== MENU SẢN PHẨM ===============");
        System.out.println("1.Thêm sản phẩm mới");
        System.out.println("2. In danh sách sản phẩm");
        System.out.println("3. Tìm sản phẩm theo khoảng giá");
        System.out.println("4. Thống kê sản phẩm đã tạo");
        System.out.println("0. THoát");
    }

    private static void AddProduct(){
        if(CountP >=100){
            System.out.println("Danh sách đã đầy, khônng thể thêm");
            return;
        }
        Product p1 = new Product();
        p1.input();
        boolean isDuplicate = false;
        for(int i=0;i<CountP;i++) {
            if (p[i].getName().equals(p1.getName())) {
                isDuplicate = true;
                break;
            }
        }
        if(isDuplicate){
            System.out.println("Sản phẩm đã tồn tại. Mời nhập sản phẩm khác");
        }else {
            p[CountP] = p1;
            CountP++;
            isDuplicate = true;
            System.out.println("Đã thêm sản phẩm thành công!");
        }

    }
    private static void ShowAllProducts(){
        if(CountP == 0){
            System.out.println("Danh sách rỗng!!");
        }
        System.out.println("Danh sách của sản phẩm");
        System.out.printf("%-10s %-20s %-10s %-10s\n","ID", "NAME", "PRICE", "WAREHOUSE_CODE");
        for(int i=0;i<CountP;i++){
            p[i].print();
        }
    }

    private static void findProductByPriceRange(){
        System.out.println("Thông tin sản phẩm trong khoảng giá 100.000 - 1.000.000");
        for(int i=0;i<CountP;i++){
            if(p[i].getPrice() >= 100000 && p[i].getPrice() <= 1000000){
                p[i].print();
            }
        }
    }
    private static void TotalAddedProducts(){

        System.out.println("Sản phẩm đã tạo: " + CountP);
    }
}