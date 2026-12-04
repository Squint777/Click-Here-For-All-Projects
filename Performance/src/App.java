import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int count = 0;
        long previousTime = System.currentTimeMillis();
        int[] ls = new int[20];
        Random random = new Random();
        for (int i = 0; i < ls.length; i++) {
            if (random.nextInt(2) == 0) {
                ls[i] = random.nextInt(20) * -1;
            } else {
                ls[i] = random.nextInt(20);
            }
        }
        for(int num1 = 0; num1 <ls.length; num1++){
            for(int num2 = 1; num2 <ls.length; num2++){
                for(int num3 = 2; num3 <ls.length; num3++){
                    for(int num4 = 3; num4 <ls.length; num4++){
                        if(ls[num1]+ls[num2]+ls[num3] == 0){
                            count++;
                        }
                    }
                }
            }
        }
        long currentTime = System.currentTimeMillis();
        System.out.println("count = "+count+" in "+(currentTime-previousTime)+" milli seconds");
    }

}
