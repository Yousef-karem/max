package ds;

public class Max { 
    public static Item max(Item[] items, int n) { 
        Item max = items[0];
        for (int i = 1; i < n; i++) {
            if (max.compareItem(items[i]) < 0) {
                max = items[i];
            }
        }
        return max;
    }
}
