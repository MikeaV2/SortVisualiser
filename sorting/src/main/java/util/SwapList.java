package util;

import java.util.ArrayList;
import java.util.List;

public class SwapList<E> extends ArrayList<E> {

    List<ArrayObserver> observers = new ArrayList<>();
    private int accessCount;

    public SwapList() {
        super();
        accessCount = 0;
    }

    public int getAccessCount() {
        return accessCount;
    }

    public SwapList(List<E> initialObjects) {
        super(initialObjects);
    }

    public SwapList(int n) {
        super(n);
    }

    public void addObserver(ArrayObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ArrayObserver observer) {
        observers.remove(observer);
    }

    private void updateObservers() {
        observers.forEach(ArrayObserver::update);

    }

    public void swap(int index1, int index2) {
        silentSwap(index1,index2);
        accessCount+=2;
        updateObservers();
    }

    public void silentSwap(int index1, int index2) {
        if (index1 < 0 || index2 < 0 || index1 >= size() || index2 >= size()) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (index1 == index2) return;
        E temp = this.get(index1);
        super.set(index1, this.get(index2));
        super.set(index2, temp);

    }

    @Override
    public E set(int index, E object) {
        E ret = super.set(index, object);
        accessCount++;
        updateObservers();

        return ret;
    }

    @Override
    public E get(int index){
        accessCount++;
        return silentGet(index);
    }


    public E silentGet(int index) {
        return super.get(index);
    }
}
