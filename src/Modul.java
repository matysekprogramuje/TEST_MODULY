import java.util.ArrayList;

public class Modul {

    private String name;

    private Modul top;
    private Modul bottom;
    private Modul left;
    private Modul right;

    private ArrayList<Item> items = new ArrayList<Item>();

    public Modul(String name) {
        this.name = name;
    }

    public Modul getLeft() {
        return left;
    }

    public void setLeft(Modul left) {
        this.left = left;
    }

    public Modul getRight() {
        return right;
    }

    public void setRight(Modul right) {
        this.right = right;
    }
    public void setItems(Item items) {
        this.items.add(items);
    }
    public ArrayList<Item> getItems() {
        return items;
    }
    public Item getItem( ){
        return items.getFirst();
    }
    public void deleteItem(Item item){
        items.remove(item);
    }
    public String getName() {
        return items.getFirst().getName();
    }
}