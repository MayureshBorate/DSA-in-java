public class Main {
    public static void main(String[] args){
        int a=15;
        int b=5;
        int sum=a+b;
        int diff=a-b;
        int mul=a*b;
        int q=a/b;
        System.out.println(sum);
        System.out.println(diff);
        System.out.println(mul);

        int age=16;
        boolean haslearnersPermit=true;
        boolean passedWrittenTest=true;
        boolean special=false;
        
        //String eligible=(age>=18 && haslearnersPermit && passedWrittenTest )?"eligible": "not eligible";
        //System.out.println(eligible);
        //String learner=(age>=16 || special )?"permit":"not permit";
        //System.out.println(learner);

        if(age>=18 && haslearnersPermit && passedWrittenTest ){
            System.out.println("Permit to have lincense");
       }
        else if(age>=16 && special){
            System.out.println("can get learners Permit");
        }
        else{
            System.out.println("Not permit to have license");
        }

    }
    
}
