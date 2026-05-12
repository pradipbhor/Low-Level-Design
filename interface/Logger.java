public class Logger {
  private Formatter formatter;
  public Logger(Formatter formatter){
    this.formatter=formatter;
  }
  public String format(String message){
    return this.formatter.format(message);
  }    

}
