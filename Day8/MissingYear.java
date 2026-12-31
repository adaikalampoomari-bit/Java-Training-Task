class MissingYear {
    public static void main(String[] args) {
        int arr[] = {105, 101, 104, 102, 106};
        System.out.println("Input Array:");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[i] > arr[j]) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("\nSorted Array:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        for(int i = 0; i < arr.length - 1; i++) {  

            if(arr[i + 1] - arr[i] != 1) {

                System.out.println("\nMissing Year: " + (arr[i] + 1));
                break;
            }
        }
    }
}