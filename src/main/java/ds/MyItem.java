package ds;

public class MyItem implements Item {
    public int key;

    public MyItem(int key) { 
        this.key = key; 
    } 

    @Override
    public int compareItem(Item it) {
        MyItem item = (MyItem) it;
        if (this.key < item.key) return -1;
        else if (this.key > item.key) return 1;
        return 0;
    }
}
