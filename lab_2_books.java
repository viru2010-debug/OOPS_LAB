import static java.lang.System.*;
class book
{
    int price,id;
    String author, title;
    static int count = 0;

    book(int price, int id, String title, String author)
    {
        this.price=price;
        this.id=id;
        this.author=author;
        this.title=title;
        count++;
    }

    void display()
    {
        out.println("Book ID: "+id+ " | Title: "+title+ " | Book Author: " +author+ " | Price: " + price );
    }

    void search(int book_id)
    {
        if (book_id == id)
            {
                out.println("Book found by id:" + id);
                display();
            }                        
    }

    void search(String title)
    {
        if (this.title.equalsIgnoreCase(title))
        {
            out.println("Book found by title: " + title);
            display();
        }
    }

    book costlier (book b)
    {
        if (price >= b.price)
        {
            return this;
        }
        return b;
    }
}

class books
{
    public static void main (String ar[])
    {
        out.println("Virupaksh | 1BM26CS487-T \n");
        
        book b = new book (780,1, "Java","Schiidlt");
        book b1 = new book (800,2,"Atomic habits","James Clear");
        book b2 = new book (550,3,"The Monk Who Sold His Ferrari","Robin Sharma");
        
        b.display();
        b1.display();
        b2.display();

        b1.search(2);
        b.search("Java");

        out.println("Costlier book: ");
        b1.costlier(b2).display();

        out.println("Total books "+ book.count);

    }
}

