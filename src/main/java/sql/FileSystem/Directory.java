package sql.FileSystem;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileComponent{

    List<FileComponent> items = new ArrayList<>();

    private String name;

    public Directory(String name){
        this.name = name;
    }

    @Override
    public void push(FileComponent fc){
        items.add(fc);
    }

    @Override
    public void ls(){
        System.out.println(name);
        for (FileComponent fc: items){
            fc.ls();
        }
    }

    @Override
    public String getName(){
        return name;
    }

}
