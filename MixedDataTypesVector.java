import java.util.Vector;
class MixedDataTypesVector{
public static void main(String args[]){

Vector<Object> v = new Vector<>();
v.add(10);
v.add(10.5);
v.add("Hello");
v.add(true);
v.add('A');

for(Object e : v){
System.out.println(e);
}

}
}