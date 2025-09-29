import java.util.Scanner;
public class Pizza{
    int price;
    private boolean veg;
    int extra_Cheeseprice=150;
    int extra_toppingprice=200;
    int backPackprice=20;
    int base_Pizzaprice;
    private boolean isExtracheeseAdded=false;
    private boolean isExtratoppingAdded=false;
    private boolean isoptedForTakeaway=false;
    Scanner sc=new Scanner(System.in);
    public Pizza(boolean veg){
        this.veg=veg;
        if(this.veg){
            this.price=300;
        }
        else{
            this.price=400;
        }
        base_Pizzaprice=this.price;
    }
    public void addextraCheese(){
        System.out.println("Need Extra cheese y/n? =>");
        char ch=sc.next().charAt(0);
        switch(ch){
            case ('y'):
                isExtracheeseAdded=true;
                this.price+=extra_Cheeseprice;
                break;
            case ('n'):
                isExtracheeseAdded=false;
                break;
        }
    }
    public void addextraToppings(){
        System.out.println("Need Extra Topping y/n? =>");
        char ch=sc.next().charAt(0);
        switch(ch){
            case ('y'):
                isExtratoppingAdded=true;
                this.price+=extra_toppingprice;
                break;
            case ('n'):
                isExtratoppingAdded=false;
                break;
        }
    }
        public void takwaway(){
                System.out.println("want takeaway y/n? =>");
                char ch=sc.next().charAt(0);
                switch(ch){
                    case ('y'):
                        isoptedForTakeaway=true;
                        this.price+=backPackprice;;
                        break;
                    case ('n'):
                        isoptedForTakeaway=false;
                        break;
                }
    }
    public void getBill(){
        String bill=" ";
        System.out.println("Pizza:"+base_Pizzaprice);
        if(isExtracheeseAdded){
            bill+="Extra cheese:"+extra_Cheeseprice+"\n";
        }
        if(isExtratoppingAdded){
            bill+="Extra toppings:"+extra_toppingprice+"\n";
        }
        if(isoptedForTakeaway){
            bill+="Takeaway:"+backPackprice+"\n";
        }
        bill+="Total Amount:"+this.price+"\n";
        System.out.println(bill);
        System.out.println("\n\n Thank You!!! Visit Again");
        System.out.println("...................................");
    }
}
