public class linearSearch {
    public static int liSearch(int number[],int key){
        for(int i=0; i< number.length; i++){
            if(number[i]== key){
            return i;
            }
        }
    return -1;
    }
public static void main(String[] args) {
        int marks[]={2,4,5,7,8,9,12,14,10,16};
        int key=10;
        int index= liSearch(marks, key);
        if(index == -1){
            System.out.println("not found");
        }else{
            System.out.println("key is at index:" +index);
        }
    }
}
    
