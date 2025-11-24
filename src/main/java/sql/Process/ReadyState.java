package sql.Process;

public class ReadyState extends  ProcessState{

    private CustomProcess customProcess;

    public ReadyState(CustomProcess customProcess){
        this.customProcess = customProcess;
    }

    @Override
    public void handle(){
        System.out.println("Process is in ready state");
        if(customProcess.getTime().compareTo(Double.parseDouble("0")) < 0){
            customProcess.setState(new TerminatedState(customProcess));
            return;
        }
        customProcess.setState(new RunningState(customProcess));
    }

}
