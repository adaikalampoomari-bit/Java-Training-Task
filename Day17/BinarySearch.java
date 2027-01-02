public class BinarySearch{
    static int search(int[] numbers,int target){
        int left=0;
        int right=numbers.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(numbers[mid]==target){
                return mid;
            }
            else if(numbers[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] numbers={4,7,12,18,25};
        int target=18;
        int result=search(numbers,target);
        if(result!=-1){
            System.out.println(target+" Found at Index: "+result);
        }else{
            System.out.println(target+" was Not Found");
        }
    }
}