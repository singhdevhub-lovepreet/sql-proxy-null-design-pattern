package sql.Process;

public class TerminatedState extends  ProcessState{

    private CustomProcess customProcess;

    public TerminatedState(CustomProcess customProcess){
        this.customProcess = customProcess;
    }

    @Override
    public void handle(){
        System.out.println("Process has been terminated");
        // ignore
    }

    @Override
    public void timeLeft(){
        System.out.println("Process is already terminated, no time left");
    }

}
