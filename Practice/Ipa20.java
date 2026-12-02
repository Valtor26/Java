package Practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Engine{
    public Engine(int engineId, String engineName, String engineType, double enginePrice) {
        this.engineId = engineId;
        this.engineName = engineName;
        this.engineType = engineType;
        this.enginePrice = enginePrice;
    }
    
    private int engineId;
    private String engineName;
    private String engineType;
    private double enginePrice;

    public int getEngineId() {
        return engineId;
    }
    public void setEngineId(int engineId) {
        this.engineId = engineId;
    }
    public String getEngineName() {
        return engineName;
    }
    public void setEngineName(String engineName) {
        this.engineName = engineName;
    }
    public String getEngineType() {
        return engineType;
    }
    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }
    public double getEnginePrice() {
        return enginePrice;
    }
    public void setEnginePrice(double enginePrice) {
        this.enginePrice = enginePrice;
    }
}

public class Ipa20 {
    public static int findAvgEnginePriceByType(Engine eng[], String engineType){
        int cnt = 0;
        int sumPrice = 0;

        for(Engine e : eng){
            if(e.getEngineType().equalsIgnoreCase(engineType)){
                sumPrice += e.getEnginePrice();
                cnt+=1;
            }
        }

        if(cnt == 0) return 0;

        return (sumPrice/cnt);
    }

    public static Engine[] searchEngineByName(Engine eng[], String engineName){
        ArrayList<Engine> engWithName = new ArrayList<>();

        for(Engine e : eng){
            if(e.getEngineName().equalsIgnoreCase(engineName)){
                engWithName.add(e);
            }
        }

        if(engWithName.size() == 0) return null;

        engWithName.sort(Comparator.comparingInt(Engine::getEngineId));

        return engWithName.toArray(new Engine[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Engine eng[] = new Engine[4];

        for(int i=0;i<4;i++){
            int engineId = sc.nextInt(); sc.nextLine();
            String engineName = sc.nextLine();
            String engineType = sc.nextLine();
            double enginePrice = sc.nextDouble(); sc.nextLine();

            eng[i] = new Engine(engineId, engineName, engineType, enginePrice);
        }

        String searchEngineType = sc.nextLine();
        String searchEngineName = sc.nextLine();

        int ans1 = findAvgEnginePriceByType(eng, searchEngineType);
        Engine ans2[] = searchEngineByName(eng, searchEngineName);

        if(ans1 > 0) {
            System.out.println(ans1);
        } else{
            System.out.println("There are no engine with given type");
        }

        if(ans2 != null){
            for(Engine e : ans2){
                System.out.println(e.getEngineId());
            }
        } else{
            System.out.println("There are no engine with the given name");
        }

        sc.close();
    }
}
