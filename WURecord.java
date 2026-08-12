
/**
 * Write a description of class WURecord here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WURecord
{
    //Attributes
    private String recordID;
    private String activityType;
    private int durationMin;
    private int countAct;
    private String date;
    private double totalTime;
    private double waterVolume;
    
    private static final double SHOWER_FLOW_RATE = 7.5; // L/min
    private static final double DISHWASHER_FLOW_RATE = 0.25; // L/min
    private static final double SHOWER_THRESHOLD = 300.0; // L
    private static final double DISHWASHER_THRESHOLD = 500.0; // L
    
    //Default Construtor
    public WURecord (){
        this.recordID = recordID;
        this.activityType = activityType;
        this.durationMin = durationMin;
        this.countAct = countAct;
        this.date = date;
        this.totalTime = calculateTotalTime();
        this.waterVolume = calculateVolume();
    }
    
    //Normal Constructor
    public WURecord (String recordID, String activityType, int durationMin, int countAct, String date){
        this.recordID = recordID;
        this.activityType = activityType;
        this.durationMin = durationMin;
        this.countAct = countAct;
        this.date = date;
        this.totalTime = calculateTotalTime();
        this.waterVolume = calculateVolume();
    }
    
    // Setters
    public void setActivityType(String activityType) {
        this.activityType = activityType;
        this.waterVolume = calculateVolume();
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    // Getters
    public String getRecordID() {
        return recordID;
    }
    
    public String getActivityType() {
        return activityType;
    }
    
    public int getDurationMin() {
        return durationMin;
    }
    
    public int getCountAct() {
        return countAct;
    }
    
    public String getDate() {
        return date;
    }
    
    public double getTotalTime() {
        return totalTime;
    }
    
    public double getWaterVolume() {
        return waterVolume;
    }
    
    private double calculateTotalTime() {
        return durationMin * countAct;
    }
    
    //Printer
    public void printer(){
        System.out.println("Record ID: " + recordID + "\nActivity Type: " + activityType + "\nDuration (min): " + durationMin + "\nCount: " + countAct + "\nDate: " + date + "\nTotal Time (min): " + totalTime + "\nWater Volume (L): " +waterVolume);
    }
    
    private double calculateVolume() {
        double flowRate = 0;
        
        if (activityType.equalsIgnoreCase("Shower")) {
            flowRate = SHOWER_FLOW_RATE;
        } else if (activityType.equalsIgnoreCase("Dishwash")) {
            flowRate = DISHWASHER_FLOW_RATE;
        }
        
        totalTime = calculateTotalTime();
        return totalTime * flowRate;
    }
    
    public String getRecordDetails() {
        return String.format(
            "Record ID: %s\n" +
            "Activity Type: %s\n" +
            "Duration (min): %d\n" +
            "Count: %d\n" +
            "Date: %s\n" +
            "Total Time (min): %.1f\n" +
            "Water Volume (L): %.1f",
            recordID, activityType, durationMin, countAct, date, totalTime, waterVolume
        );
    }
    
    public void updateDuration(int durationMin) {
        this.durationMin = durationMin;
        this.totalTime = calculateTotalTime();   
        this.waterVolume = calculateVolume();
    }
    
    public void updateCountActivity(int countAct) {
        this.countAct = countAct;
        this.totalTime = calculateTotalTime();
        this.waterVolume = calculateVolume();
    }
    
    public String displayTip() {
        double threshold;
        
        if (activityType.equalsIgnoreCase("Shower")) {
            threshold = SHOWER_THRESHOLD;
        } else if (activityType.equalsIgnoreCase("Dishwash")) {
            threshold = DISHWASHER_THRESHOLD;
        } else {
            return "No specific threshold available for this activity.";
        }
        
        if (waterVolume > threshold) {
            return String.format(
                "Tip: Your %s used %.1fL of water, which exceeds the recommended threshold of %.1fL.\n" +
                "Consider reducing the duration or frequency to save water!",
                activityType, waterVolume, threshold
            );
        } else {
            return String.format(
                "Great job! Your %s used %.1fL of water, which is within the recommended threshold of %.1fL.",
                activityType, waterVolume, threshold
            );
        }
    }
}
