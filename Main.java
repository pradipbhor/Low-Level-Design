public class Main {
    public static void main(String[] args) {
        Logger logger=new Logger(new JsonFormatter());
        System.out.println(logger.format("server is started on port 8080"));
        Logger logger2=new Logger(new PlainFomatter());
        System.out.println(logger2.format("server is started on port 8080"));

    }
}
