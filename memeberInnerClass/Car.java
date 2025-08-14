package memeberInnerClass;

public class Car {

    private String modelno;
    private boolean isEngineOn;

    public Car(String modelno) {
        this.modelno = modelno;
        this.isEngineOn = false;
    }

    class Engine
    {
        void start()
        {
            if(!isEngineOn)
            {
                isEngineOn=true;
                System.out.println(modelno + "Engine started");
            }
            else
            {
                System.out.println(modelno + "Engine is already on");
            }
        }

        void stop()
        {
            if(isEngineOn)
            {
                isEngineOn=false;
                System.out.println(modelno + "Engine stopped");
            }
            else
            {
                System.out.println(modelno + "Engine is already off");
            }
        }
    }
}
