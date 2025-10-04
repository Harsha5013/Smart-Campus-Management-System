import java.util.HashMap;
import java.util.Map;

class FeeManager {
    private Map<Integer, Double> studentFees = new HashMap<>();

    public void payFee(int studentId, double amount) {
        studentFees.put(studentId, amount);
        System.out.println("Fee paid: " + amount + " for Student " + studentId);
    }
}
