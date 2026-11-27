class bookconstructor {
    String title;
    String author;
    bookconstructor(String title,String author) {
        this.title = title;
        this.author = author;

    }
    void display() {
        System.out.println("the:"+title+"is"+author);
    }
    
}
class Ebook extends bookconstructor{
    String sub;
    Ebook(String title,String author,String sub){
        super(title,author);
        this.sub = sub;

    }
    void dispaly2(){
        display();
        System.out.println("subjext is :"+sub);
    }
}
