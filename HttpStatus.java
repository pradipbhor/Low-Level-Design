public enum HttpStatus {
    OK(200, "OK"), 
    BAD_REQUEST(400, 
    "Bad Request"), 
    NOT_FOUND(404, "Not Found"), 
    INTERNAL_SERVER_ERROR(500, "Internal Server Error");
    
    private int statusCode;
    private String message;

    HttpStatus(int statusCode,String message){
        this.statusCode=statusCode;
        this.message=message;
    }
    public boolean isSuccess(){
        if(this.statusCode<400) return true;
        return false;
    }
    public int getStatus(){
        return statusCode;
    }
    public String getMessage(){
        return message;
    }
    public void display(){
        System.out.println(this.message);
    }
    public static HttpStatus fromCode(int statusCode){
        if(statusCode==HttpStatus.OK.getStatus()) return HttpStatus.OK;
        else if(statusCode==HttpStatus.BAD_REQUEST.getStatus()) return HttpStatus.BAD_REQUEST;
        else if(statusCode==HttpStatus.NOT_FOUND.getStatus()) return HttpStatus.NOT_FOUND;
        else if(statusCode==HttpStatus.INTERNAL_SERVER_ERROR.getStatus()) return HttpStatus.INTERNAL_SERVER_ERROR;
        return null;
    }
}
