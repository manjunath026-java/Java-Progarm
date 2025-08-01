package Thread;

import javax.swing.plaf.PanelUI;

public class Runner1 implements   Runnable{
    @Override
    public void run(){
        for(int i=0; i<10; i++){
            try{
                Thread.sleep(1000);
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
