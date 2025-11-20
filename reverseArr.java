public class reverseArr {
    public static void reverse(int numbers[]){
        int first =0, last= numbers.length-1;
        //swap
        while (first< last) {// we apply this condition for avoid unnessary swaping(duplicity).
            int temp= numbers[last];
            numbers[last]=numbers[first];
            numbers[first]=temp;
            first++;
            last--;
            
        }
    }
    public static void main(String[] args) {
        int numbers[]={4,5,8,7,9,2};
        reverse(numbers);
        //print
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+ " ");
        }
        System.out.println();
    }
}
