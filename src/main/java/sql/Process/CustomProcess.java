package sql.Process;

public class CustomProcess {

    private ProcessState state;

    public Double getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    public ProcessState getState() {
        return state;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTime(Double time) {
        this.time = time;
    }

    private String name;
    private Double time;

    public CustomProcess(){
        this.state = new ScheduledState(this);
    }

    public void setState(ProcessState state){
        this.state = state;
    }

    public void execute(){
        state.handle();
    }

}
