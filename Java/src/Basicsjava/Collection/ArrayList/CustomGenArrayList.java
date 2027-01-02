package Basicsjava.Collection.ArrayList;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

//T is for Type parameter which is chosen at compile time provided  by user
//<t> can be any wrapper or String or even our own Custom class
//  CustomGenArrayList <String>obj=new CustomGenArrayList<>();
public class CustomGenArrayList<T> implements Iterable<T> {

    //array of object[] is created because it is the root/parent class for every other class present inside java
    //it can hold reference of any type,
    //and  we cannot directly create array of generic type T[DEFAULT_SIZE], ie T[] data=new T[DEFAULT_SIZE];
    // due to type erasure as it is only present at compile time and <T> is replaced with <Object> for
    // unbounded types simple (<T>) at runtime so it has no correct type to create array so object[] is used
    //it is the main array where list elements are stored
    private Object[] data;

    //defines the default size or in simple terms can say default capacity which is 10 similar to
    //arraylist implementation
    private static final int DEFAULT_SIZE = 10;

    //initially size is empty(0) because of no element present
    private int size = 0;

    //constructor (no-args) which creates an array object[] with default size 10 above we only declared array
    //here we are actually creating an array object with new Object[DEFAULT_SIZE]; when an object of
    //CustomGenArrayList <T> this class is created
    public CustomGenArrayList() {
        this.data = new Object[DEFAULT_SIZE];
    }

    //takes <T> type as parameter <T> can be anything wrapper,string,custom class and first checks if the
    //current array is full or not if no then adds the elements in array(data) as when we add element the
    //size will be incremented so first add element in the current size initially size is 0 so for first
    //element insertion it does data[0]=value we provide like if <T> is String, and we pass "laxman" then
    // data[0]="laxman" size++ means size=size+1 ie size=0+1=1 so size will now be 1 as only first element
    // is present so this same size increments happen when we add new elements
    //if size is full meaning the array is full or has occupied every index with some value like default capacity
    //that is 10 is full then resize the array by 100% that is 20 element and then add all the previous element
    //in the new list first ie copy and in the 10th index (for first resize I'm talking) because array index
    //starts from 0 and if array is full meaning all 9 index have some value so after resizing the size becomes
    //20 but the as array starts from 0 so 0 to 19 index are present as till 9 index are occupied already with some
    // value so we add it in 10th index the new resized array
    //example first array is [null,null,null,null,null,null,null,null,null,null,null]
    //if we do add(10) then it add it in 0th index it adds value 10 in 0th index and size becomes 1
    //    [10,null,null,null,null,null,null,null,null,null]
    public void add(T num) {
        if (isFull()) {
            resize();
        }
        data[size++] = num;
    }

    //mainly it resize the array by 100% what it does is first it creates a new array with 10 more element than the
    //previous one that is 20 and copies the element presents in first array in the second array using
    // System.arraycopy(data, 0, temp, 0, size); this method and  it does not return the instance of
    //that array instead what it does is the array which we created in constructor named data had reference to an array
    //object initially with size 10 as discussed above so initially what we do is instead data[] pointing to
    //the array created at first with capacity 10 will now point to the newly created array which we created now
    // Object []temp=new Object[data.length*2]; this one (data=temp;) so we only change the object it is pointing
    //to first data[] was pointing to firstly created array with size 10 now it points to newly (resized)
    //array with size 20 simple first data was pointing to data=new Object[DEFAULT_SIZE];
    // now data= new Object[DEFAULT_SIZE*10]; newly created array this happens for every resize so for
    //next resize size becomes 30 as before it was 20 second resize I'm saying
    //example if we have an array with 10 elements[1,2,3,4,5,6,7,8,9,10] and every index has some value
    //and user wants to add new value then we need to resize by 100% so we create array with 20 elements
    //[1,2,3,4,5,6,7,8,9,10,null,null,null,null,null,null,null,null,null,null] so it creates new
    // array with size 20 as default value is null so null is added and one simple things data change of object
    //data was pointing to data was first pointing to data=[1,2,3,4,5,6,7,8,9,10] after resize
    //data=[1,2,3,4,5,6,7,8,9,10,null,null,null,null,null,null,null,null,null,null] so we just
    //assign new array to data and insertion happens automatically  after that in add function in newly
    //created array
    private void resize() {
        Object[] temp = new Object[data.length * 2];
        System.arraycopy(data, 0, temp, 0, size);
        //        for(int i=0;i<size;i++)
        //        {
        //            temp[i]=data[i];
        //        }
        //both can be used
        data = temp;
    }

    //checks if array is full or not using length we can know the number of slots(capacity of array) initially
    // it will be 10 as default capacity is 10present in array and size stores the actual no of elements
    //stored in array capacity and size are two different things one example:suppose we create a instance of
    //this class so as default capacity is 10 the capacity ie length will be 10 but size will be 0 as we have
    //still not added any element in the list so list is empty suppose we add one element now size is 1 and
    //length will be 10 only as it defines capacity of how much element this array can store and size actual
    //elements present so the condition is simple here is size==length return true or false
    //one scenario we have a newly created list we have only added five elements so size=10 and length=10
    //so 10==5 is false and return false and again one more scenario suppose we have another list where we have
    //filled the initial capacity is size=10 and length=10 as both are same and there is no other slot left
    //to add new entry it returns true saying it is full
    private boolean isFull() {
        return data.length == size;
    }

    //to properly display array elements it is overridden we are only printing the element present in array
    //meaning only the slot which are occupied
    @Override
    public String toString() {
        return "CustomGenArrayList{" +
                "data=" + Arrays.toString(Arrays.copyOf(data, size)) +
                ", size=" + size +
                '}';
    }

    //removes last element using same logic as remove(int) but this removes from last
    public T removeLast() {
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }
        T removed = (T) data[--size];
        data[size] = null;
        return removed;
    }

    //used to remove element from a particular index first check if array is empty if empty then throw exception
    //and to check if index is valid we have one method checkIndex(index); if it fails then that method
    // throws exception and program is stopped if no then the remaining execution continues . we fetch
    //the value first we need to remove we do down casting here, although it is unsafe but as know that
    //in that index (T) type value is present, and  we need to send specific element to the user instead
    //sending more general ie object type we do this T removed=(T) data[index];
    //after that we start a loop from index to size-1 because we need to delete one slot
    // and shift every element after the deleted element to the left backward side by1 because suppose
    // if one element gets deleted for ex suppose our array is [10,20,30,40,50,60]
    //                                                               0  1  2  3  4  5 size
    //    we want to remove 2nd index element ie 30 so what we do is first get that element firstT removed = (T) data[--size]
    //    //start a loop from index that is 2 to 4 (size-1) because while we remove size will be deducted by 1
    //so size -1 so we loop and do data[i]=data[i+1] so every element gets overwritten by its next value
    //that is 30 with 40 in first iteration i1=[10,20,40,40,50]
    //next i2=[10,20,40,50,50,60]
    //next i3=[10,20,40,50,60,60]
    //so after completing the loop the last value is duplicated as there is no next value to be overwritten
    //but the 30 element is successfully removed using shifting technique
    //so what we do is before decrementing size by 1 we assign data[--size]=null; first assign null to
    //the decremented element to show no value is present then decrement by 1
    public T remove(int index) {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        checkIndex(index);
        T removed = (T) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    //used to get the element based on the index first checks index validation checkIndex(index);
    //if succeeds return the element using down-casting same as explained above
    public T get(int index) {
        checkIndex(index);
        return (T) (data[index]);
    }

    //set replaces the element bases on the specified index and value provided first  checkIndex(index);
    //and assigns value basically overwrites the previous value is lost and changed with new value provided
    // if user calls method like set(2,100) [10,20,30,40,50] so this is the array and after replacing
    //it changes to [10,20,100,40,50]
    public void set(int index, T value) {
        checkIndex(index);
        data[index] = value;
    }

    //returns th size of array suppose if array have 5 elements[10,20,30,40,50] returns size 5
    public int size() {
        return size;
    }

    //returns true if array is empty or returns false basically if size is 0 return true otherwise false
    public boolean isEmpty() {
        return this.size == 0;
    }

    //helper method it checks if index is valid or not using some conditions if valid returns nothing
    //if invalid throws error
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bound: index: " + index + " size: " + size);
        }
    }

    //laxman will explain this
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int pointer = 0;

            @Override
            public boolean hasNext() {
                return pointer < size;
            }

            @Override
            public T next() {
                return get(pointer++);
            }
        };
    }

    public static void main(String[] args) {
        CustomGenArrayList<String> obj = new CustomGenArrayList<>();
        obj.add("java");
        obj.add("c++");
        obj.add("python");
        obj.add("js");
        obj.add("Golang");
        System.out.println(obj);
        //      after creation array is ["java","c++","python","js","Golang"]
        obj.removeLast(); //removes Golang so now array contains
        //        ["java","c++","python","js"]
        System.out.println(obj);
        obj.remove(1); //removes c++ from index 1 so shifting happens so
        //["java","python","js"] remains
        System.out.println(obj);
        obj.set(2, "html"); //js get replaced with HTML so
        //        ["c++","python","html"]
        System.out.println(obj);
        System.out.println(obj.size); //3
        System.out.println(obj.isEmpty()); //false
        for (String s : obj) {
            System.out.println(s);
        }
    }
}