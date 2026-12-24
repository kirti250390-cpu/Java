import java.util.Vector;

class VectorMethods{
public static void main(String args[]){

Vector<String> vector = new Vector<>();

vector.add("JPR");
vector.add("DCN");
vector.add("MIC");

vector.add(1,"PWP");

System.out.println("Size of the vector: "+vector.size());

String element = vector.get(2);
System.out.println("Element at index 2: "+element);

vector.remove(2);
System.out.println("Vector after removing element at index 2: "+vector);

vector.remove("DCN");
System.out.println("Vector after removing 'DCN'?: "+vector);

boolean contains = vector.contains("JPR");
System.out.println("Does the vector contain 'JPR'?: "+vector);

String firstElement = vector.firstElement();
System.out.println("First element: "+firstElement);

String lastElement = vector.lastElement();
System.out.println("Last element: "+lastElement);

vector.clear();
System.out.println("Vector after clearing all element: "+vector);

}
}