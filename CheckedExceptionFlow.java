import java.io.IOException;
public class CheckedExceptionFlow {
    public static void main(String[] args) {
       firstFunction();
        System.out.println("Pragram continues..");
    }
    static void firstFunction(){
    try{
    secondfunction();
    }
    catch(IOException e){
        System.out.println(e.getMessage());
    }
    }
    static void secondfunction() throws IOException{
    thirdfunction();
    }
    static void thirdfunction() throws IOException{
    throw new IOException();
    }
}
