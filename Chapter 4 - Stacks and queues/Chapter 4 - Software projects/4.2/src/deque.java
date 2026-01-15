// deque.java
// Работа с двухсторонней очередью
////////////////////////////////////////////////////////////////
class DequeMy {
    private int maxSize;
    private long[] queArray;
    private int front;
    private int rear;
    private int nItems;
    //-------------------------------------------------------------
    public DequeMy(int s)          // Конструктор
    {
        maxSize = s;
        queArray = new long[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }
    //-------------------------------------------------------------
    public void addLast(long j)   // Вставка элемента в конец очереди
    {
        if(rear == maxSize-1)         // Циклический перенос
            rear = -1;
        queArray[++rear] = j;         // Увеличение rear и вставка
        nItems++;                     // Увеличение количества элементов
    }
    //-Task# 4.2---------------------------------------------------
    public void addFirst(long j)   // Вставка элемента в начало очереди
    {
        if(--front < 0)         // Циклический перенос
            front = queArray.length - 1;
        queArray[front] = j;         // Уменьшение front и вставка
        nItems++;                     // Увеличение количества элементов
    }
    //-------------------------------------------------------------
    public long removeFirst()         // Извлечение элемента в начале очереди
    {
        long temp = queArray[front++]; // Выборка и увеличение front
        if(front == maxSize)           // Циклический перенос
            front = 0;
        nItems--;                      // Уменьшение количества элементов
        return temp;
    }
    //-Task# 4.2---------------------------------------------------
    public long removeLast()         // Извлечение элемента в конце очереди
    {
        long temp = queArray[rear--]; // Выборка и уменьшение rear
        if(rear < 0)           // Циклический перенос
            rear = queArray.length - 1;
        nItems--;                      // Уменьшение количества элементов
        return temp;
    }
    //-------------------------------------------------------------
    public long peekFirst()      // Чтение элемента в начале очереди
    {
        return queArray[front];
    }
    //-Task# 4.3---------------------------------------------------
    public long peekLast()      // Чтение элемента в начале очереди
    {
        return queArray[rear];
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
    //-Task# 4.1---------------------------------------------------
    public void displayStack() {
        for (int i = 0, n = front; i < nItems; i++, n++) {
            if (n == queArray.length)
                n = 0;
            System.out.print(queArray[n] + " ");
        }
        System.out.println();
    }
//-------------------------------------------------------------
}  // Конец класса Deque
////////////////////////////////////////////////////////////////
class DequeApp {
    static void main() {
        DequeMy d = new DequeMy(5);

        d.addLast(10);

        d.displayStack();
        System.out.println("Remove last: " + d.removeLast());
        d.displayStack();
        System.out.println("Is empty: " + d.isEmpty());

        d.addLast(30);
        d.addLast(50);

        d.displayStack();
        System.out.println("Remove first: " + d.removeFirst());


        d.addFirst(20);
        d.addFirst(40);

        d.displayStack();

        d.addLast(60);
        d.addFirst(70);

        System.out.println("Is full: " + d.isFull());
        d.displayStack();
    }
} // Конец класса DequeApp
