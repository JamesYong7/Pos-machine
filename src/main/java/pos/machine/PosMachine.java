package pos.machine;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class PosMachine {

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


}
