class T{
static int t=1;
static void book(String u){
System.out.println(u+" try");
try{Thread.sleep(50);}catch(Exception e){}
if(t>0){t--;System.out.println(u+" ok");}
else System.out.println(u+" fail");
}
static synchronized void sbook(String u){book(u);}
public static void main(String[]a){
new Thread(()->book("A")).start();
new Thread(()->book("B")).start();
new Thread(()->sbook("C")).start();
new Thread(()->sbook("D")).start();
}}