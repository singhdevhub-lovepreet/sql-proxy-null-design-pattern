package sql.FileSystem;

public interface FileComponent {
    
    String getName();
    void ls();
    void push(FileComponent fc);
}
