public class StudentUtil {
    
    /**
     * grade A B C
     * A B C => POINT 4.0, 3.0, 2.0
     * 
     * If studeent grade = A, A, A and B for 4 courses taken in semester
     * then GPA =( 4.0 + 4.0 + 4.0 + 3.0 )/4.0 = 3.75
     * 
     * studentIdList = {1001, 1002} ~ Includes student IDs
     * studentsGrades = { { 'A', 'A', 'A', 'B' }, { 'A', 'B', 'B' } } 
     * 
    */
    

    public static double[] calculateGPA(int[] studentIdList, char[][] studentsGrades) {
        // your code
        double[] gpa = new double[studentIdList.length];
     
        for(int a = 0; a< studentsGrades.length; a++){
           
           double points = 0.0;
           
          for(char c : studentsGrades[a]){
               
                points += switch (c){
                  case 'A' -> 4.0;
                  case 'B' -> 3.0;
                  case 'C' -> 2.0;
                  default -> 0.0;
              };
            //   System.out.printf("Grade %c => %f", c, points);
            //   System.out.println("");
          }
        //   System.out.println("======");
          gpa[a] = points/studentsGrades[a].length;
       }
       
    //   System.out.print("[");
    //   for(double x : gpa){
    //       System.out.print(x);
    //         System.out.print(", ");
    //   }
    //     System.out.print("]");
       
       return gpa;
    }
    
    public static int[] getStudentsByGPA(double lower, double higher, int[] studentIdList, char[][] studentsGrades) {
         /**
         * lower = 3.2
         * higher = 3.5
         * studentIdList = {1001, 1002}
         * studentsGrades = { { 'A', 'A', 'A', 'B' }, { 'A', 'B', 'B' } }
         * output: {1002}
         * 1001 is not part of output as that student's GPA 3.75 is not within the range 3.2 & 3.5.
        */
        
       
        int count = 0;
        // perform parameter validation. Return null if passed parameters are not valid
        // if lower or higher is a negative number or if lower > higher, then the method should return a null, i.e., return null;
        
        if(lower < 0 || higher < 0 || lower > higher) {
            return null;
        }
        else{
            // invoke calculateGPA
            double[] gpa = calculateGPA(studentIdList, studentsGrades); //[3.75, 3.25, 3.6666666666666665 ]
           
            
            for(int x = 0; x < gpa.length; x++){
                // System.out.printf("%f >= %f && %f <= %f \n\n",gpa[x], lower, gpa[x], higher);
                if(gpa[x] >= lower && gpa[x] <= higher ){
                    // System.out.println("masuk = "+gpa[x]);
                    // System.out.println("studentIdList = "+studentIdList[x]);
                    count = count + 1;
                }
            }
            
            
            int[] xyz = new int[count];
            int temp = 0;
            for(int x = 0; x < gpa.length; x++){
               
                if(gpa[x] >= lower && gpa[x] <= higher ){
                    xyz[temp++] = studentIdList[x];
                }
            }
            
            System.out.println(xyz[0]);
            
            
            // construct the result array and return it. You would need an extra for loop to compute the size of the resulting array
            return xyz;
            
        }
        
        
    }
    
}