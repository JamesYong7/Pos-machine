package pos.machine;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class PosMachine {
    public static HashMap<String,Integer> transferBarListToMap(List<String> inputList){
        HashMap<String,Integer> barMapWithAmount = new LinkedHashMap<>();
        for (String item : inputList) {
            barMapWithAmount.put(item, barMapWithAmount.getOrDefault(item, 0) + 1);
        }
        return barMapWithAmount;
    }

    public static boolean checkListIfEmpty(List<String> inputList){
        return inputList == null || inputList.isEmpty();
    }

    public static boolean checkValidSingleItem(List<String> inputList){
        List<Item> allItems = ItemsLoader.loadAllItems();
        for (String item : inputList) {
            boolean isValid = false;
            for (Item validItem : allItems) {
                if (item.equals(validItem.getBarcode())) {
                    isValid = true;
                    break;
                }
            }
            if (!isValid) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkValidBarcode(List<String> inputList){
        return !checkListIfEmpty(inputList) && checkValidSingleItem(inputList);
    }

    public static String generateSingeItemReceipt(HashMap<String,Integer> barMapWithAmount, String item){
        Item thisItem = findItemFromList(ItemsLoader.loadAllItems(), item);
        String result = "Name: "+ thisItem.getName() + ", Quantity: " + barMapWithAmount.get(item) + ", Unit price: " + thisItem.getPrice()  +
                " (yuan), Subtotal: " + thisItem.getPrice()*barMapWithAmount.get(item)  + " (yuan)";
        return result;
    }

    public static int getSingleItemSubTotalPrice(HashMap<String,Integer> barMapWithAmount, String item){
        return findItemFromList(ItemsLoader.loadAllItems(), item).getPrice()*barMapWithAmount.get(item);
    }

    public static Item findItemFromList(List<Item> allItems, String specificItem){
        for (Item item : allItems) {
            if(Objects.equals( item.getBarcode(),specificItem)){
                return item;
            }
        }
        return null;
    }


}
