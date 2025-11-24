package sql;

import sql.FileSystem.Directory;
import sql.FileSystem.File;
import sql.FileSystem.FileComponent;
import sql.Process.CustomProcess;
import sql.Process.TerminatedState;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        CustomProcess process = new CustomProcess();
//
//        process.setTime(Double.parseDouble("20"));
//        while(!(process.getState() instanceof TerminatedState)){
//            process.execute();
//        }
//        System.out.println(process.getState());
        FileComponent music = new Directory("music");
        FileComponent eminem = new File("eminem");
        FileComponent classical = new Directory("classical");
        FileComponent lata = new Directory("lata");
        FileComponent sartaj = new Directory("sartaj");

        classical.push(lata);
        classical.push(sartaj);
        music.push(eminem);
        music.push(classical);
        music.ls();
    }
}
