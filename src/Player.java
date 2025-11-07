import java.lang.reflect.Array;
import java.util.ArrayList;

public class Player {
    private int items;
    private ArrayList<Item> Inv = new ArrayList<Item>();

    public ArrayList<Item> getInv (){
        return Inv;
    }
    public void setInv(Item inv){
        Inv.add(inv);
    }
}
