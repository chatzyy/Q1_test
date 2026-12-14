public class BloodPressure {

     public static String calculateMap(int systolic, int diastolic) {
        if (systolic == diastolic){
            return "lllegaArgument";
        } 
        else if (systolic >= 140 || diastolic >= 90){
            return  "HIGH";
        }
        else if (systolic < 90 || diastolic < 60) {
            return  "LOW";
        }
        else if (systolic >= 120 || diastolic >= 80){
            return  "AT_RISK";
        }
        else {
            return "NORMAL";
        }
        }
}