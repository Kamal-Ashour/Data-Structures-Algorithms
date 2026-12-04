package Quiz.Q2;

public class MultiDimensionalArrays {

    public static void main(String[] args) {
        int[][] assessments = {{85, 90}, {70, 80}, {95, 88}};
        System.out.println("---------- Student Assessments -----------");
        displayStudents(assessments);
    }

    public static void displayStudents(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("\nStudent " + (i + 1));
            for (int j = 0; j < array[i].length; j++) {
                System.out.println("Assessment " + (j + 1) + " = " + array[i][j]);
            }
        }
        System.out.println("\nDisplay Successfully ...");
    }
}
