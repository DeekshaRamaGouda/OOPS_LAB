interface Parkingcharge{
public double calculatecharge();
public void displaydetails();
}
abstract class Vehicleparking implements Parkingcharge{
String number;
String type;
int hours;
Vehicleparking(String number,String type,int hours){
this.number=number;
this.type=type;
this.hours=hours;
}
public void displaydetails(){
System.out.println("vehicle number:"+ number);
System.out.println("vehicle type:"+ type);
System.out.println("parking hours:"+ hours);
System.out.println("parking charge:"+ "Rs:"+calculatecharge());
}
}
class Twowheeler extends Vehicleparking{
Twowheeler(String number,int hours){
super(number,"two wheeler",hours);
}
public double calculatecharge(){
if(hours<=2){
return hours*20;
}
else{
return (2*20)+(hours-2)*10;
}
}
}
class Fourwheeler extends Vehicleparking{
Fourwheeler(String number,int hours){
super(number,"four wheeler",hours);
}
public double calculatecharge(){
if(hours<=2){
return hours*50;
}
else{
return (2*50)+(hours-2)*30;
}
}
}
public class charge{
public static void main(String[] args){
System.out.println("two wheeler details");
Twowheeler t=new Twowheeler("ka34gh67",6);
t.displaydetails();
System.out.println("four wheeler details");
Fourwheeler f=new Fourwheeler("ka78gh94",4);
f.displaydetails();
}
}





