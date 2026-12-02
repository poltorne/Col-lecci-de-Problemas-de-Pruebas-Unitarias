package task;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Composed implements Task{

    protected List<Task> list = new ArrayList<>();

    public void addSubtask(Task subtask){
        if (subtask == null) {
            throw new IllegalArgumentException("La subtarea no puede ser null");
        }
        list.add(subtask);
    }

    public BigDecimal costInEuros(){
        BigDecimal total = BigDecimal.valueOf(0);
        for(Task task : list ){
            total = total.add(task.costInEuros());
        }
        return total;
    }
}
