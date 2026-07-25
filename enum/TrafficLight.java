import java.lang.classfile.TypeAnnotation.TargetType;

public enum TrafficLight{
    YELLOW(5,"YELLOW"),
    RED(30,"RED"),
    GREEN(30,"GREEN");

    private int duration;
    private String displayName;

    TrafficLight(int duration,String displayName){
        this.duration=duration;
        this.displayName=displayName;
    }
    public int getDuration(){
        return this.duration;
    }
    public String getDisplayName(){
        return this.displayName;
    }

    public TrafficLight next(TrafficLight light){
        if(light==TrafficLight.RED) return TrafficLight.GREEN;
        else if(light==TrafficLight.GREEN) return TrafficLight.YELLOW;
        else return TrafficLight.RED; 
    }
    public void display(TrafficLight light){
        System.out.println("color: "+light.getDisplayName()+" \n duration: "+light.getDuration());
    }

}