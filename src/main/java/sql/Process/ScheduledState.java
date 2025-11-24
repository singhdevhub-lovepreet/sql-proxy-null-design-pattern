package sql.Process;

public class ScheduledState extends ProcessState {

    private CustomProcess customProcess;

    public ScheduledState(CustomProcess customProcess){
        this.customProcess = customProcess;
    }

    @Override
    public void handle(){
        System.out.println("Process is in scheudled state");
        if(customProcess.getTime().compareTo(Double.parseDouble("0")) < 0){
            customProcess.setState(new TerminatedState(customProcess));
            return;
        }
        customProcess.setState(new ReadyState(customProcess));
    }

    @Override
    public void timeLeft(){
        System.out.println("Time left for this process is "+ customProcess.getTime().toString());
    }

}
