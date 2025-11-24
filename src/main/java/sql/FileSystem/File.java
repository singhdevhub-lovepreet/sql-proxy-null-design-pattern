package sql.FileSystem;

public class File implements FileComponent {

    private String name;

    public File(String name){
        this.name = name;
    }

    @Override
    public void ls(){
        System.out.println(name);
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public void push(FileComponent fc){
        // ignored
    }



}
