public class LinearSearch{
    static int search(int[] numbers,int target){
        for(int index=0;index<numbers.length;index++){
            if(numbers[index]==target){
                return index;     
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] numbers={18,7,25,4,12};
        int target=4;
        int index=search(numbers,target);
        if(index >= 0){
            System.out.println(target + " Found at Index: "+index);
        }else{
            System.out.println(target + " was Not Found");
        }
    }
}