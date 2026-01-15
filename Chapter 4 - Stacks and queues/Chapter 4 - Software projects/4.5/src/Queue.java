public class Queue {
    private int maxSize;
    private Store.Person[] queArray;
    private int front;
    private int rear;
    private int nItems;
    //-------------------------------------------------------------
    public Queue(int s) {        // Конструктор
        maxSize = s;
        queArray = new Store.Person[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }
    //-------------------------------------------------------------
    public void insert(Store.Person j)   // Вставка элемента в конец очереди
    {
        if(rear == maxSize-1)         // Циклический перенос
            rear = -1;
        queArray[++rear] = j;         // Увеличение rear и вставка
        nItems++;                     // Увеличение количества элементов
    }
    //-------------------------------------------------------------
    public Store.Person remove()         // Извлечение элемента в начале очереди
    {
        Store.Person temp = queArray[front++]; // Выборка и увеличение front
        if(front == maxSize)           // Циклический перенос
            front = 0;
        nItems--;                      // Уменьшение количества элементов
        return temp;
    }
    //-------------------------------------------------------------
    public Store.Person peekFront()      // Чтение элемента в начале очереди
    {
        return queArray[front];
    }
    //-------------------------------------------------------------
    public boolean isEmpty()    // true, если очередь пуста
    {
        return (nItems==0);
    }
    //-------------------------------------------------------------
    public boolean isFull()     // true, если очередь заполнена
    {
        return (nItems==maxSize);
    }
    //-------------------------------------------------------------
    public int size()           // Количество элементов в очереди
    {
        return nItems;
    }
//-------------------------------------------------------------
}  // Конец класса Queue
