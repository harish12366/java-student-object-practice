 class Student{
    int id;
    String name;
    int mark;


 }





 class Main{
    public static void main(String[] args) {
        int [] marks = {51,67,34,98,97};
        int lowest;
        int highest;
        int average =0;
        for(int i=0;i<marks.length;i++){
            System.out.println("Mark " + (i+1) + ": " + marks[i]);
            average+=marks[i];

        }
            highest = marks[0];
            lowest = marks[0];
        for(int i=1;i<marks.length;i++){
            if(marks[i]>highest){
                highest=marks[i];
            }
            if(marks[i]<lowest){
                lowest=marks[i];
            }
        }
        System.out.println("highest: "+highest);
        System.out.println("lowest:" +lowest);
        System.out.println("Average:" +average/marks.length);

        for(int mark : marks ){
            System.out.println(mark);
        }


        int[][] studentMarks = {
          {80, 75, 90},
          {65, 70, 72},
          {95, 88, 91}
        };

        for(int i =0;i<studentMarks.length;i++){
            int total =0;
            for(int j=0;j<studentMarks[i].length;j++){
                System.out.print(studentMarks[i][j]+" ");
                total+=studentMarks[i][j];
            }
            System.out.println();
            System.out.println("Student"+(i+1)+" "+"total:" +total);

            System.out.println();
        }

        int[][]sMarks={
            {89,90},
            {87,98,99},
            {67,78,56,71}
        };
        for(int i=0;i<sMarks.length;i++){
            for(int j=0;j<sMarks[i].length;j++){
                System.out.print(sMarks[i][j]+" ");
            }
            System.out.println();
        }

       Student s1 = new Student();
        s1.id = 101;
        s1.name = "Arun";
        s1.mark = 85;

        Student s2 = new Student();
        s2.id = 102;
        s2.name = "Bala";
        s2.mark = 90;

        Student s3 = new Student();
        s3.id = 103;
        s3.name = "sreeni";
        s3.mark = 78;

        Student s4 = new Student();
        s4.id = 104;
        s4.name = "Deepak";
        s4.mark = 95;

        Student s5 = new Student();
        s5.id = 105;
        s5.name = "Karthik";
        s5.mark = 88;

        Student stu[] ={s1,s2,s3,s4,s5};
        int max = stu[0].mark;
        for(int i=0;i<stu.length;i++){
            System.out.println(stu[i].name + "-" + stu[i].id + "-" + stu[i].mark);
            if(stu[i].mark>max){
                max=stu[i].mark;
            }
    
        }
        System.out.println("high Mark " +max); 

        


    }
}