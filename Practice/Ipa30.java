package Practice;

import java.util.*;

import javax.print.Doc;

class Document{
    public Document(int id, String title, String folderName, int pages) {
        this.id = id;
        this.title = title;
        this.folderName = folderName;
        this.pages = pages;
    }
    private int id;
    private String title;
    private String folderName;
    private int pages;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getFolderName() {
        return folderName;
    }
    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }
    public int getPages() {
        return pages;
    }
    public void setPages(int pages) {
        this.pages = pages;
    }
}

public class Ipa30 {
    public static Document[] docsWithOddPages(Document docs[]){
        ArrayList<Document> arr = new ArrayList<>();

        for(Document d : docs){
            if(d.getPages()%2 != 0){
                arr.add(d);
            }
        }

        if(arr.isEmpty()) return null;

        arr.sort(Comparator.comparingInt(Document::getId));

        return arr.toArray(new Document[0]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Document docs[] = new Document[4];

        for(int i=0;i<4;i++){
            int id = sc.nextInt(); sc.nextLine();
            String title = sc.nextLine();
            String folderName = sc.nextLine();
            int pages = sc.nextInt(); sc.nextLine();

            docs[i] = new Document(id, title, folderName, pages);
        }

        Document ans[] = docsWithOddPages(docs);

        if(ans != null){
            for(Document d : ans){
                System.out.println(d.getId() + " " + d.getTitle() + " " + d.getFolderName() + " " + d.getPages());
            }
        } else{
            System.out.println("No books with odd pages");
        }

        sc.close();
    }
}
