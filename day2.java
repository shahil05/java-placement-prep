public class day2 {
// student marks analyzer
// Exercise 1 — Student marks analyser
// Create a method analyseMarks(int[] marks) that prints: the highest mark, lowest mark, average, and whether the student passed (average ≥ 60). Call it from main with at least 5 marks.
// Hint: write 4 separate helper methods — findMax, findMin, findAverage, isPassed. Call them all inside analyseMarks. Each method does ONE job.

  public static int highest(int[] arr){
    int max = arr[0];
    for(int i=1; i<arr.length; i++){
        if(arr[i]>max){
            max = arr[i];
        }
    }
    return max;

  }
  public static int lowest(int[] arr){
    int min = arr[0];
    for(int i=1; i<arr.length; i++){
        if(arr[i]<min){
            min = arr[i];
        }
    }
    return min;

  }
  public static int average(int[] arr){
    int sum = 0;
    for(int i=0; i<arr.length; i++){
        sum +=arr[i];
    }
    return sum/arr.length;

  }
  public static void passcheck(int[] arr){
    for(int i=0; i<arr.length; i++){
        if(arr[i] >= 60){
            System.out.println("student " + (i + 1) + " has passed");
        }
        else{
            System.out.println("student " + (i + 1) + " has failed");
        }
    }
  }
//   Exercise 2 — Array reversal
// Write reverse(int[] arr) that reverses the array in-place using the two-pointer technique. No new array, no Collections.reverse. Print before and after. The logic: left=0, right=arr.length-1, swap using a temp variable, then left++, right-- until they meet.
   public static void reverse(int[] arr){
       int l = 0;
       int r = arr.length-1;
        while(l<r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }    
   }

// Exercise 3 — Overloaded calculator
// Write three versions of multiply — for two ints, three ints, and two doubles. Call all three from main. Bonus: make it return a formatted String like "3 × 4 = 12".   
 public static int add(int a, int b){
     int prod = a * b;
     System.out.println(a + " × " + b + " = " + prod);
     return prod;
 }
 public static double add(double a, double b){
     double prod = a * b;
     System.out.println(a + " × " + b + " = " + prod);
     return prod;
 }
 public static int add(int a, int b, int c){
     int prod = a * b * c;
     System.out.println(a + " × " + b + " × " + c + " = " + prod);
     return prod;
 }



 public static void main(String[] args){
    int[] marks = {40,70,85,92,20};
    System.out.println(highest(marks));
    System.out.println(lowest(marks));
    System.out.println(average(marks));
    passcheck(marks);
    add(2,3);
    add(2.5,3.5);
    add(1,2,3);

    System.out.print("Before: ");
    for(int i = 0; i < marks.length; i++) {
        System.out.print(marks[i] + " ");
    }
    System.out.println(); 

    
    reverse(marks);

    
    System.out.print("After:  ");
    for(int i = 0; i < marks.length; i++) {
        System.out.print(marks[i] + " ");
    }
    System.out.println();
    

 }
    
}
