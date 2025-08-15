public class Main {
    public static void main(String[] args) {
        int[] myArray = new int[] {8,12,56,03,5};
        int lastIndex = myArray.length -1;

        //меняем местами первый и последний элементы массива
        int tempVariable = myArray[0];
        myArray[0] = myArray[lastIndex];
        myArray[lastIndex] = tempVariable;

        //выводим на экран сумму первого и среднего элементов массива
        System.out.println(tempVariable + myArray[lastIndex / 2]);
    }
}