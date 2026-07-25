public class Main {
    public static void main(String[] args) {
        Formatter jsonFormatter=new JsonFormatter();
        Logger logger=new Logger(jsonFormatter);
        String str1=logger.log("Server started on port 8080");
        System.out.println(str1);

        Formatter planFormatter=new PlainFormatter();
        Logger logger2=new Logger(planFormatter);
        String str2=logger2.log("Server started on port 8080");
         System.out.println(str2);
    }
}