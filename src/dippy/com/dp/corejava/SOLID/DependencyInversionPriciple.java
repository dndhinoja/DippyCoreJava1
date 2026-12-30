package dippy.com.dp.corejava.SOLID;

public class DependencyInversionPriciple {
    public static void main(String[] args) {
        //aa priciple par j dependency Injection kaam kre chhe...
        //Dont' inject class inside other class as dependency
        //please do interface/abstract class as dependency
        //interface Battery{}
        //class Car{
            //Battery battery = new EVCarBattery(); anyway(Constructor/setter injection) can be inject
        // }

        //so that,
        //class EVCarBattery implement Battery{}
    }
}
