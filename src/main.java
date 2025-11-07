import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Modul jedna = new Modul("jedna");
        Modul dva = new Modul("dva");
        Modul tri = new Modul("tri");
        Modul ctyri = new Modul("ctyri");
        Modul pet = new Modul("pet");
//        cos to janku cos to sned

//       player
        Player hrac = new Player();

        jedna.setLeft(dva);
        jedna.setRight(tri);
        tri.setLeft(jedna);
        tri.setRight(ctyri);
        ctyri.setLeft(tri);
        ctyri.setRight(pet);
        dva.setRight(jedna);

//        itemy vytvareni
        Item chleba = new Item("chlebicek", 10);
        Item klic = new Item("klicek", 11);
        Item telefon = new Item("phone", 2);
        Item muffin = new Item("muffinek", 4);
        Item cernyDite = new Item("cernousek", 1);


        jedna.setItems(chleba);
        dva.setItems(klic);
        tri.setItems(telefon);
        ctyri.setItems(muffin);
        pet.setItems(cernyDite);


        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        Modul rightNow = jedna;
        while(true){

            System.out.println("jsi v modulu: "+rightNow);
            if (rightNow.getItems().isEmpty()) {
            } else {
                System.out.println("veci na zemi jsou: "+rightNow.getItems());
                System.out.println("chces sebrat item?");
                System.out.println("1 = ano");
                System.out.println("2 = ne");
                System.out.println("exit = konec");
                System.out.println("3 = ukazat inventar");
                input = sc.nextLine();
                if(input.equals("exit")){
                    break;
                }
                if(input.equals("1")){
                    hrac.setInv(rightNow.getItem());
                    rightNow.deleteItem(rightNow.getItem());
                } else if(input.equals("3")){
                    if (hrac.getInv().isEmpty()){
                        System.out.println("Inventar mas prazdny.");
                    } else {
                        System.out.println(hrac.getInv());
                    }
                }
            }


            if(rightNow.getLeft() == null){
                System.out.println("muzes se presunout do mistnosti"+rightNow.getRight());
                System.out.println("1. = "+rightNow.getRight());
                input = sc.nextLine();
                if(input.equals("1")){
                    rightNow =  rightNow.getRight();
                } else if (!input.equals("exit")) {
                    break;
                }
            } else if(rightNow.getRight().equals(null)){
                System.out.println("muzes se presunout do mistnosti"+rightNow.getLeft());
                System.out.println("1. = "+rightNow.getLeft());
                input = sc.nextLine();
                if(input.equals("1")){
                    rightNow =  rightNow.getLeft();
                } else if (!input.equals("exit")) {
                    break;
                }
            } else{
                System.out.println("muzes se presunout do mistnosti"+rightNow.getRight()+" nebo "+rightNow.getLeft());
                System.out.println("1. = "+rightNow.getLeft());
                System.out.println("2. = "+rightNow.getRight());
                input = sc.nextLine();
                if(input.equals("1")){
                    rightNow =  rightNow.getLeft();
                } else if (input.equals("2")) {
                    rightNow =  rightNow.getRight();
                } else if (!input.equals("exit")) {
                    break;
                }
            }
            clear();
        }
    }
    public static void clear (){
        for (int i = 0; i < 300; i++) {
            System.out.println();
        }
    }
}
