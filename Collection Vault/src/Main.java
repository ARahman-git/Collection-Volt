import java.util.ArrayList;

public class Main {
    public static int calculateSum(ArrayList<Integer> numbers){
        int sum = 0;
        for (int i = 0; i < numbers.size(); i++){
            sum += numbers.get(i);
        }
        return sum;
    }

    public static int findMax(ArrayList<Integer> numbers){
        int max = numbers.get(0);
        for (int i = 0; i< numbers.size(); i++){
            if (numbers.get(i) > max){
                max = numbers.get(i);
            }
        }
        return max;
    }

    public static int findMin(ArrayList<Integer> numbers){
        int min = numbers.get(0);
        for (int i = 0; i < numbers.size(); i++){
            if (numbers.get(i)< min){
                min = numbers.get(i);
            }
        }
        return min;
    }

    public static double findAverage(ArrayList<Integer> numbers){
        int sum = calculateSum(numbers);
        return (double) sum /numbers.size();

    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 10; i++){
            numbers.add(i);
        }

        //System.out.println(numbers);

        int total =  calculateSum(numbers);
        //System.out.println("total sum of array " + total);

        int maxNumbers = findMax(numbers);
       // System.out.println(maxNumbers);

        int minNumber = findMin(numbers);
        //System.out.println(minNumber);

        double average = findAverage(numbers);
        //System.out.println(average);


    }
}