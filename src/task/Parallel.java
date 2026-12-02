package task;

public class Parallel extends Composed implements Task {

    @Override
    public int durationInDays(){
        int valorMax = 0;
        for (Task task : list){
            int days = task.durationInDays();
            if(days > valorMax){
                valorMax = days;
            }
        }
        return valorMax;
    }
}
