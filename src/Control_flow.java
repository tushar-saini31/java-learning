public class Control_flow {
    public static void main(String[] argc)
    {
        int age=20;
        if(age>18)
        {
            System.out.println("you are elegible");
        }
        else{
            System.out.println("not eligibel");
        }
        //ladder
        int aage=18;
        if(aage==18)
        {
            System.out.println("you are 18");
        }
        else if(aage>=18)
        {
            System.out.println("you are above or eqaul to 18");
        }

        //while loop
        int j=0;
        int n=10;
        while(j<n)
        {
            System.out.println(j);
            j++;
        }
        int num=10;
        do{
            System.out.println("value of N:"+num);
            num--;
        }
        while(num>0);

        String day="Sunday";

        switch(day){
            case "monday"->System.out.println("this is monday");
            case "tuesday"-> System.out.println("this is tuesdday");
            default ->System.out.println("weekend be happy in you day");
        }

    }


}

