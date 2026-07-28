public interface Manage<T> {
    void add(T item);
    void delete(int index);
    void update(int index, T item);
    void display();
}
