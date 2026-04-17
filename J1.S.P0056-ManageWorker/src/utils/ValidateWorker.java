package utils;

import model.Worker;
import java.util.ArrayList;

public class ValidateWorker {

    public boolean checkDuplicateId(ArrayList<Worker> list, String id) {
        for (Worker w : list) {
            if (w.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    public boolean inputString(String name) {
        return name.matches("[A-Za-z ]+");
    }
}