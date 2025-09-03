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
        return "Name: "+ thisItem.getName() + ", Quantity: " + barMapWithAmount.get(item) + ", Unit price: " + thisItem.getPrice()  +
                " (yuan), Subtotal: " + thisItem.getPrice()*barMapWithAmount.get(item)  + " (yuan)";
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

    public static String generateReceipt(List<String> inputList){
        HashMap<String,Integer> barMapWithAmount = transferBarListToMap(inputList);
        StringBuilder receipt = new StringBuilder();
        int totalPrice = 0;
        receipt.append("***<store earning no money>Receipt***\n");
        for(String item: barMapWithAmount.keySet()){
            receipt.append(generateSingeItemReceipt(barMapWithAmount,item)).append("\n");
            totalPrice += getSingleItemSubTotalPrice(barMapWithAmount,item);
        }

        receipt.append("----------------------\n");
        receipt.append("Total: ").append(totalPrice).append(" (yuan)\n");
        receipt.append("**********************");
        return receipt.toString();
    }

    public static String printReceipt(List<String> inputList) throws Exception {
        if(!checkValidBarcode(inputList)){
            throw new Exception("Have valid barcode in list, please try again!");

        }
        return generateReceipt(inputList);
    }
}
