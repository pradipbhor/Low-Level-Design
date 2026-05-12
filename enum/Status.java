public enum Status {
   FAILURE("failure"),SUCESS("success");
   private final String value;
   Status(String value){
    this.value=value;
   } 
   public String getStatus(){
    return this.value;
   }
}
