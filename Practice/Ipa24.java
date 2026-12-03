package Practice;

import java.util.*;

class Inventory{
    public Inventory(String inventoryId, int maximumQuantity, int currentQuantity, int threshold) {
        this.inventoryId = inventoryId;
        this.maximumQuantity = maximumQuantity;
        this.currentQuantity = currentQuantity;
        this.threshold = threshold;
    }
    private String inventoryId;
    private int maximumQuantity;
    private int currentQuantity;
    private int threshold;
    public String getInventoryId() {
        return inventoryId;
    }
    public void setInventoryId(String inventoryId) {
        this.inventoryId = inventoryId;
    }
    public int getMaximumQuantity() {
        return maximumQuantity;
    }
    public void setMaximumQuantity(int maximumQuantity) {
        this.maximumQuantity = maximumQuantity;
    }
    public int getCurrentQuantity() {
        return currentQuantity;
    }
    public void setCurrentQuantity(int currentQuantity) {
        this.currentQuantity = currentQuantity;
    }
    public int getThreshold() {
        return threshold;
    }
    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }
}

public class Ipa24 {
    public static Inventory[] replenish(Inventory inv[], int limit){
        ArrayList<Inventory> invWithLimit = new ArrayList<>();

        for(Inventory i : inv){
            if(i.getThreshold() <= limit){
                invWithLimit.add(i);
            }
        }

        if(invWithLimit.isEmpty()) return null;

        return invWithLimit.toArray(new Inventory[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Inventory inv[] = new Inventory[4];

        for(int i=0;i<4;i++){
            String inventoryId = sc.nextLine();
            int maximumQuantity = sc.nextInt(); sc.nextLine();
            int currentQuantity = sc.nextInt(); sc.nextLine();
            int threshold = sc.nextInt(); sc.nextLine();

            inv[i] = new Inventory(inventoryId, maximumQuantity, currentQuantity, threshold);
        }

        int limit = sc.nextInt(); sc.nextLine();

        Inventory ans[] = replenish(inv, limit);

        if(ans != null){
            for(Inventory i : ans){
                if(i.getThreshold() > 75){
                    System.out.println(i.getInventoryId() + " Critical Filling");
                } else if(i.getThreshold() > 50){
                    System.out.println(i.getInventoryId() + " Moderate Filling");
                } else{
                    System.out.println(i.getInventoryId() + " Non-Critical Filling");
                }
            }
        } else{
            System.out.println("No items within the given limit");
        }
    }
}
