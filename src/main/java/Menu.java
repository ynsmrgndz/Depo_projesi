import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    List<Product> products = new ArrayList<>();

    public void start(){

    boolean running = true;

    while (running){

        System.out.println("1-  Urun ekle");
        System.out.println("2-  Urunleri listele");
        System.out.println("3-  Urun sil");
        System.out.println("4-  Urun guncelle");
        System.out.println("5-  Cikis");
        System.out.println("Seciminiz : ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // buffer temizleme

        switch (choice){
            case 1:
                addProduct();
                break;
            case 2:
                listProducts();
                break;
            case 3:
                removeProduct();
                break;
            case 4:
                updateProduct();
                break;
            case 5:
                running = false; // donguyu durdurur
                System.out.println("Programdan cikiliyor..");
                break;
            default:
                System.out.println("Gecersiz bir tuslama yaptiniz");

        }
    }


    }

    public void addProduct(){
        System.out.print("Ürün adı: ");
        String name = scanner.nextLine();

        System.out.print("Ürün fiyatı: ");
        double price = scanner.nextDouble();

        System.out.print("Ürün miktarı: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // buffer temizleme

        Product newProduct = new Product(name,price,quantity);
        products.add(newProduct);
        System.out.println(" Urun basari ile eklendi ");
        System.out.println(" ");

    }
    public void listProducts(){
        if (products.isEmpty()){
            System.out.println("henuz urun eklenmemis");
        }else {
            System.out.println(" \n Urun listesi: ");
            for(int i = 0; i<products.size(); i++){
                System.out.println((i+1)+ "." + products.get(i));
            }
        }
    }

    public void removeProduct(){

        if (products.isEmpty()) {
            System.out.println("Henuz urun eklenmemis , silinecek urun yok ");
            return;
        }
        listProducts();

            System.out.print("lutfen silmek istediginiz urunun numarasini girin");
            int index = scanner.nextInt();
            scanner.nextLine();
        if (index<1 || index>products.size()){
            System.out.println("Gecersiz urun numarasi!!");
        }else {
            Product removed = products.remove(index-1);
            System.out.println("Urun basariyla silindi: " + removed);
        }


    }
    public void updateProduct(){
        if (products.isEmpty()){
            System.out.println("Henuz  urun eklenmemis");
            return;
        }
        listProducts();

        System.out.println("lutfen guncellemek istediginiz urun numarasini girin");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index<1 || index>products.size()){
            System.out.println("Gecersiz urun numarasi");
            return;
        }
        Product selected = products.get(index-1);

        System.out.println("Yeni urun adini girin (mevcut: " + selected.getName()+ "): ");
        String newName = scanner.nextLine();

        System.out.print("Yeni fiyatı girin (mevcut: " + selected.getPrice() + "): ");
        double newPrice = scanner.nextDouble();

        System.out.print("Yeni miktarı girin (mevcut: " + selected.getQuantity() + "): ");
        int newQuantity = scanner.nextInt();
        scanner.nextLine();

        selected.setName(newName);
        selected.setPrice(newPrice);
        selected.setQuantity(newQuantity);

        System.out.println("Urun basariyla guncellendi.");

    }


}
