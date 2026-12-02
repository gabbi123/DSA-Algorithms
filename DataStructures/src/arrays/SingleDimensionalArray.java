package arrays;

public class SingleDimensionalArray {
    int[] intArray = null;

    public SingleDimensionalArray(int size){
        intArray = new int[size];

        for(int i = 0; i < intArray.length; i++){
            intArray[i] = Integer.MIN_VALUE;
        }
    }

    public void Insert(int index, int value){
        try{
            if(intArray[index] == Integer.MIN_VALUE){
                intArray[index] = value;
                System.out.println("Inserted successfully");
            }
            else{
                System.out.println("Element already available");
            }
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Insertion at index out of bound");
        }
    }

    public int Read(int index){
        int value = Integer.MIN_VALUE;
        try{
            value = intArray[index];
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Index out of bound");
        }
         return value;
    }

    public void Traverse() {
        try{
            for(int index = 0; index < intArray.length; index++){
                System.out.println(intArray[index]);
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void Search(int value){
        for(int index = 0; index < intArray.length; index++) {
            if(intArray[index] == value){
                System.out.println("Value found at index " + index);
                return;
            }
        }
        System.out.println("Element not found");
    }

    public void Delete(int index){
        try {
            intArray[index] = Integer.MIN_VALUE;
            System.out.println("Element deleted at index " + index);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of bound of array");
        }
    }
}

