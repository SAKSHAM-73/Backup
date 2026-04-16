package CH10;
class OnlineLibrary{
    public String [][]book=new String[100][2];
    OnlineLibrary()
    {
        for (int i=0;i<this.book.length;i++){
            this.book[i][0]="";this.book[i][1]="Borrowed";}
    }

    void setBook(String name,int index) {
        this.book[index-1][0]=name;
        this.book[index-1][1]="Available";
        System.out.println(name+" has been added!");
    }
    int indexOfBook(String name){
        for(int i=0;i<this.book.length;i++)
        {
            if (name.equals( this.book[i][0]))
                return i;
        }return -1;
    }
    void issueBook(String name){
        int index=indexOfBook(name);
        if (index!=-1&&this.book[index][1].equals("Available"))
            this.book[index][1]="Borrowed";

    }
    void returnBook(String name){
        int index=indexOfBook(name);
        this.book[index][1]="Available";
    }
    void showAvailableBooks(){
        for (int i=0;i<this.book.length;i++)
        {
            if(this.book[i][1].equals("Available"))
                System.out.println(this.book[i][0]);
        }
}
public class Library {

    }

    public static void main(String[] args) {
        OnlineLibrary l=new OnlineLibrary();
        l.setBook("Harry potter",1);
        l.setBook("Loop",2);
        l.setBook("DSA",3);
        l.showAvailableBooks();
        l.issueBook("DSA");
        l.issueBook("Loop");
        l.showAvailableBooks();
        l.returnBook("DSA");
        l.showAvailableBooks();
    }
}
