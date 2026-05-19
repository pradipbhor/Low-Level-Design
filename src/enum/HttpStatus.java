public enum HttpStatus {
    OK(200, "OK"), 
    BAD_REQUEST(400, "Bad Request"), 
    NOT_FOUND(404, "Not Found"), 
    INTERNAL_SERVER_ERROR(500, "Internal Server Error");

    private final int stausCode;
    private final String message;

    HttpStatus(int status,String message){
        this.stausCode=status;
        this.message=message;
    }

    public void display(){
        System.out.println("Status Code : "+stausCode + " message: "+message);
    }
    public int getCode(){
        return stausCode;
    }
    public String getMessage(){
        return message;
    }

    public boolean isSuccess(){
        if(this.stausCode<400) return true;
        return false;
    }
    public static HttpStatus fromCode(int statusCode){
        if(BAD_REQUEST.getCode() == statusCode) return BAD_REQUEST;
        if(OK.getCode()==statusCode) return OK;
        if(NOT_FOUND.getCode()==statusCode) return NOT_FOUND;
        return INTERNAL_SERVER_ERROR;
    }


}
