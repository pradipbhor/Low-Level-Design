package encapsulation.exercise1;

import java.util.List;
import java.util.ArrayList;

class TemperatureSensor{
    private List<Double> temperatureList;
    public TemperatureSensor(){
        this.temperatureList=new ArrayList<>();
    }
    public void addReading(Double temperature){
        if(temperature<-50 || temperature>150) return;
        temperatureList.add(temperature);
    }
    public Double getAverage(){
        int size = temperatureList.size();
        if(size==0) return 0.0;
        Double total = 0.0;
        for(Double temp:temperatureList) total+=temp;
        double value=total/size;
        return Math.round(value * 100.0) / 100.0;
    }

    public int getReadingCount(){
        return temperatureList.size();
    }
    public List<Double> getReadings(){
        return temperatureList;
    }

}