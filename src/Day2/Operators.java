package Day2;

public class Operators {
    public static void main(String[] args) {
//        // Arithmetic operator + - * / %
//            int a=20,b=10;
//        System.out.println("The sum is "+(a+b));
//        System.out.println("The sustraction is "+(a-b));
//        System.out.println("The multiplication is "+(a*b));
//        System.out.println("The division is "+(a/b));
//        System.out.println("The reminder is "+(a%b));
//
//        // Relational operator > >= < <= == !=
//        System.out.println(a>b);
//        System.out.println(a>=b);
//        System.out.println(a<b);
//        System.out.println(a<=b);
//        System.out.println(a==b);
//        System.out.println(a!=b);

//        //logical operator && || !
//        boolean x=true,y=false;
//        System.out.println(x&&y);
//        System.out.println(x||y);
//        System.out.println(!x);
//        System.out.println(!y);
        // Increment and decrement operators ++ --
//        int a=10;
//        int b=a++;
//        int c=++a;
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);
        // Assignment operators = += -= *= /= %=
//        int a=10;
//        a+=30; //40
//        a-=30; //-20
//        a*=30; //300
//        a/=30; //0
//        a%=30; //10
//        System.out.println(a+=30);
//        System.out.println(a-=30);
//        System.out.println(a*=30);
//        System.out.println(a/=30);
//        System.out.println(a%=30);

        //conditional/ ternary operator ?:
        //var=exp ? true : false
//        int a=20,b=30;
//        int c=a>b ? a:b;
//        System.out.println(c);
//        int a = 20, b = 30, c;
//
//        if (a > b) {
//            c = a;
//        } else {
//            c = b;
//        }
//        System.out.println(c);
//
        int age=18;
        String vote=null;
        if (age>18){
            vote="eligible";
        }else{
            vote="not eligible";
        }
        System.out.println(vote);
        String voting=age>18 ? "eli" : "not";
        System.out.println(voting);
    }


}
