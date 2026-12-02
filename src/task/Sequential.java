package task;

public class Sequential extends Composed implements Task{

    @Override
    public int durationInDays(){
        int totalDays = 0;
        for(Task task : list){
            totalDays += task.durationInDays();
        }
        return totalDays;
    }
}
