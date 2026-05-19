public enum TrafficLight {
    RED(30),
    GREEN(25),
    YELLOW(5);

    final int duration;
    TrafficLight(int duration){
        this.duration = duration;
    }

    public int getDuration(){
        return duration;
    }
    public TrafficLight next(){
        if(this==RED) return GREEN;
        if(this==GREEN) return YELLOW;
        return RED;
    }
    public void display(){
        System.out.println("Color : " + this +
                           " Duration : " + duration + "s");
    }
}
