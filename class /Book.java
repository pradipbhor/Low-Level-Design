class Book {
    private String  title;
    private String author;
    private String isbn;
    private boolean isAvliable;
    public Book(String title,String author,String isbn){
        this.title=title;
        this.author=author;
        this.isbn=isbn;
        this.isAvliable=true;
    }

    public String borrowBook(){
        if(!this.isAvliable) return Status.FAILURE.getStatus();
        this.flipAvaliable();
        return Status.SUCESS.getStatus();
        
    }
    private void flipAvaliable(){
        this.isAvliable=!this.isAvliable;
    }
    public String returnBook(){
        if(this.isAvliable) return Status.FAILURE.getStatus();
        this.flipAvaliable();
        return Status.SUCESS.getStatus();
    }
    public void displayInfo(){
        String result= "Title :"+this.title+"\n Author : "+this.author+ "\n ISBN : "+this.isbn+"\n avliable :"+this.isAvliable;
        System.out.println(result);
    }
    
}

