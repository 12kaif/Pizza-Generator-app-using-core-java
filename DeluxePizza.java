import java.util.Scanner;
public class DeluxePizza extends Pizza{
    public DeluxePizza(boolean veg){
        super(veg);
    }
    public void addExtraCheese(){
        this.price+=extra_Cheeseprice;
    }
    public void addExtraToppings(){
        this.price+=extra_toppingprice;
    }   
    public static void main(String[] args) {
        System.out.println("Welcome to PIZZAMANIA");
        System.out.println("Pizza:(1.Veg Pizza  2.Non-Veg Pizza  3.DeluxVeg Pizza 4.DeluxNon-Veg Pizza)====>");
        Scanner sc=new Scanner(System.in);
        int ch=sc.nextInt();
        switch (ch) {
            case 1:
                Pizza vegpizza=new Pizza(true);
                vegpizza.addextraCheese();
                vegpizza.addextraToppings();
                vegpizza.takwaway();
                vegpizza.getBill();
                break;
            case 2:
                Pizza non_vegpizza=new Pizza(true);
                non_vegpizza.addextraCheese();
                non_vegpizza.addextraToppings();
                non_vegpizza.takwaway();
                non_vegpizza.getBill();
                break;
            case 3:
                DeluxePizza veg=new DeluxePizza(true);
                veg.base_Pizzaprice=550;
                veg.addextraCheese();
                veg.addextraToppings();
                veg.takwaway();
                veg.getBill();
                break;
            case 4:
                DeluxePizza nonveg=new DeluxePizza(true);
                nonveg.base_Pizzaprice=550;
                nonveg.addextraCheese();
                nonveg.addextraToppings();
                nonveg.takwaway();
                nonveg.getBill();
                break;
            default:
                System.out.println("Sorry Enter again");
                break;
        }
    }
}






