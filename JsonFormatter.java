public class JsonFormatter implements Formatter{
    public JsonFormatter(){}
    public String format(String message){
        return "{\"log \": "+message+"\"}";
    }
}
