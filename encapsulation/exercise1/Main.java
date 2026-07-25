package encapsulation.exercise1;

public class Main {
    public static void main(String[] args){
        TemperatureSensor sensor=new TemperatureSensor();
        sensor.addReading(22.5);
        sensor.addReading(23.1);
        sensor.addReading(200.0);  // Should be rejected
        sensor.addReading(-10.0);

        System.out.println("Count: " + sensor.getReadingCount());  // 3
        System.out.println("Average: " + sensor.getAverage()); 
    }
}
