public class linearForString {
    public static int liStrSearch(String arr[],String key){
        for(int i=0; i< arr.length;i++){
            if(arr[i].equals(key)){
                return i;
            }
        }
        return -1;

    }
    public static void main(String[] args){
        String menu[]={"Samose", "pakore", "idli", "momo"};
        String key="idli" ;
        int index= liStrSearch(menu, key);
        if(index == -1){
            System.out.println("not found");
        }else{
            System.out.println("key is at index:" +index);
        }
    }
    
}
