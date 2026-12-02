class BusReservation
{
boolean seat=true;
void book(){
if(seat){
try{
Thread.sleep(100);
}
catch(Exception e){}
System.out.println("seat booked");
seat=false;
}
else
   System.out.println("seat not available");
}
synchronized void bookSync()
{
if(seat)
{
System.out.println("seat booked");
seat=false;
}
else
System.out.println("seat not available");
}
}
public class busbook{
public static void main(String[] args)throws Exception{
BusReservation b=new BusReservation();
System.out.println("without synchronization");
Thread t1=new Thread(()->b.book());
Thread t2=new Thread(()->b.book());
t1.start();
t2.start();
t1.join();
t2.join();
b.seat=true;
System.out.println("with synchronization");
Thread t3=new Thread(()->b.book());
Thread t4=new Thread(()->b.book());
t3.start();
t4.start();
}
}



