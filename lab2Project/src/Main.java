public class Main {
    public static void main(String[] args){
        System.out.println(fabianno(50));
    }

    static int fabianno(int index){
        if(index <= 2){
            return 1;
        }
        return (fabianno(index-1) + fabianno(index-2));
    }
    
}
