public class largest_smallestNum {
// -infinity= Interger. MIN_VALUE
//  infinity=  Interger. MAX_VALUE
    public static int getLargest(int number1[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<number1.length; i++){
               if(largest <number1[i]){
                largest =  number1[i];
                }
        }
        return largest;
    }
        public static int getSmallest(int number2[]){
            int smallest= Integer.MAX_VALUE;
            for(int i=0; i<number2.length; i++){
               if(smallest > number2[i]){
                smallest =  number2[i];
                }
            }
            return smallest;
        }
        
    
    
    public static void main(String[] args) {
        int number1[]= {1,5,6,9,8,7,3,6};
        int number2[]= {2,5,7,8,9,6,1,3};
        System.out.println("largest value is: "+ getLargest(number1));
        System.out.println("smallest value is: "+ getSmallest(number2));
    }
}


