package sql.Process;

public class RunningState extends ProcessState{

    private CustomProcess customProcess;

    public RunningState(CustomProcess customProcess){
        this.customProcess = customProcess;
    }

    @Override
    public void handle(){
        System.out.println("Process is in running state");
        if(customProcess.getTime().compareTo(Double.parseDouble("0")) < 0){
            customProcess.setState(new TerminatedState(customProcess));
            return;
        }
        customProcess.setTime(customProcess.getTime() - 10); // Running -> Terminated
        customProcess.setState(new ScheduledState(customProcess));
    }

}
