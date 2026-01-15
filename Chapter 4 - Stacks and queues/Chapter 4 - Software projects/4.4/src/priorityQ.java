// priorityQ.java
// Работа с приоритетной очередью
// Запуск программы: C>java PriorityQApp

import java.io.IOException;

////////////////////////////////////////////////////////////////
class PriorityQ
{
    // Элементы массива сортируются по значению ключа,
    // от максимумa (0) до минимума (maxSize-1)
    private int maxSize;
    private long[] a;
    private int nItems;
    //------------------------------------------------------------
    public PriorityQ(int s)          // Конструктор
    {
        maxSize = s;
        a = new long[maxSize];
        nItems = 0;
    }
    //-Task# 4.4---------------------------------------------------
    public void insert(long item) {  // Вставка элемента
        a[nItems++] = item;
    }
    //------------------------------------------------------------
    public long remove() {           // Извлечение минимального элемента
        int min = 0;
        for (int i = 1; i < nItems; i++) {
            if (a[i] < a[min])
                min = i;
        }
        long temp = isEmpty() ? -1 : a[min];
        for (int i = min; i < nItems - 1; i++) {
            a[i] = a[i + 1];
        }
        nItems--;
        return temp;
    }
    //------------------------------------------------------------
    public long peekMin() {          // Чтение минимального элемента
        long min = a[0];
        for (int i = 1; i < nItems; i++) {
            if (a[i] < min)
                min = a[i];
        }
        return min;
    }
    //------------------------------------------------------------
    public boolean isEmpty()         // true, если очередь пуста
    { return (nItems==0); }
    //------------------------------------------------------------
    public boolean isFull()          // true, если очередь заполнена
    { return (nItems == maxSize); }
    //-------------------------------------------------------------
    public void insertionSort()
    {
        int in, out;
        for(out=1; out<nItems; out++)     // out - разделительный маркер
        {
            long temp = a[out];            // Скопировать помеченный элемент
            in = out;                      // Начать перемещения с out
            while(in>0 && a[in-1] >= temp) // Пока не найден меньший элемент
            {
                a[in] = a[in-1];            // Сдвинуть элемент вправо
                --in;                       // Перейти на одну позицию влево
            }
            a[in] = temp;                  // Вставить помеченный элемент
        }
    }
    //-------------------------------------------------------------
    public void displayStack() {
        //---------------------------------------------------------
        // Вывод без приоритета
//        for (int i = 0; i < nItems; i++) {
//            System.out.print(queArray[i] + " ");
//        }
//        System.out.println();
        //---------------------------------------------------------
        // С приоритетом
        insertionSort();
        for (int i = nItems - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        //---------------------------------------------------------
    }
//------------------------------------------------------------
}  // Конец класса PriorityQ
////////////////////////////////////////////////////////////////
class PriorityQApp
{
    public static void main(String[] args) throws IOException
    {
        PriorityQ thePQ = new PriorityQ(5);
        thePQ.insert(30);
        thePQ.insert(50);
        thePQ.insert(10);
        thePQ.insert(40);
        thePQ.insert(20);

        //System.out.println(thePQ.peekMin());
        thePQ.displayStack();

        System.out.println(thePQ.remove());

        thePQ.displayStack();

//        while( !thePQ.isEmpty() )
//        {
//            long item = thePQ.remove();
//            System.out.println("Удаляем приоритетный: " + item);  // 10, 20, 30, 40, 50
//            thePQ.displayStack();
//        }
//        System.out.println("");
    }
//------------------------------------------------------------
}  // Конец класса PriorityQApp