// bubbleSort.java
// Пузырьковая сортировка
// Запуск программы: C>java BubbleSortApp

////////////////////////////////////////////////////////////////
class ArrayBub
{
    private long[] a;                 // Ссылка на массив a
    private int nElems;               // Количество элементов данных
    //-------------------------------------------------------------
    public ArrayBub(int max)          // Конструктор
    {
        a = new long[max];             // Создание массива
        nElems = 0;                    // Пока нет ни одного элемента
    }
    //-------------------------------------------------------------
    public void insert(long value)    // Вставка элемента в массив
    {
        a[nElems] = value;             // Собственно вставка
        nElems++;                      // Увеличение размера
    }
    //-------------------------------------------------------------
    public void display()             // Вывод содержимого массива
    {
        for(int j=0; j<nElems; j++)       // Для каждого элемента
            System.out.print(a[j] + " ");  // Вывод
        System.out.println("");
    }
    //-------------------------------------------------------------
    public void bubbleSort()
    {
        int out, in;
        for(out=nElems-1; out>1; out--)   // Внешний цикл (обратный)
            for(in=0; in<out; in++)        // Внутренний цикл (прямой)
                if( a[in] > a[in+1] )       // Порядок нарушен?
                    swap(in, in+1);          // Поменять местами
    }
    //-------------------------------------------------------------
    private void swap(int one, int two)
    {
        long temp = a[one];
        a[one] = a[two];
        a[two] = temp;
    }
    //-------------------------------------------------------------
}  // Конец класса ArrayBub
////////////////////////////////////////////////////////////////
class BubbleSortApp
{
    public static void main(String[] args)
    {
        int maxSize = 100000;         // Размер массива
        ArrayBub arr;                 // Ссылка на массив
        arr = new ArrayBub(maxSize);  // Создание массива
//        arr.insert(77);               // Вставка 10 элементов
//        arr.insert(99);
//        arr.insert(44);
//        arr.insert(55);
//        arr.insert(22);
//        arr.insert(88);
//        arr.insert(11);
//        arr.insert(00);
//        arr.insert(66);
//        arr.insert(33);

        /* Упражнения-------------------------------------------
        // Заполнение массива

        // Случайными числами
        for (int i = 0; i < maxSize; i++) {
            //arr.insert(new Random().nextInt(maxSize - 1));
            arr.insert((long) (Math.random() * (maxSize - 1)));
        }

        // Обратной сортировкой
        for (int i = maxSize; i > 0; i--) {
            arr.insert(i);
        }

        // Прямая сортировка
        for (int i = 1; i <= maxSize; i++) {
            arr.insert(i);
        }

        // Время начала операции (для измерения скорости выполнения)
        long startTime = System.currentTimeMillis();

        arr.display();                // Вывод элементов
        arr.bubbleSort();             // Сортировка методом вставки 100 000 элементов
                                      //  * при random заполнении(12397 mSec)
                                      //  * при обратной сортировке (2453 mSec)
                                      //  * уже отсортированный (800 - 1100 mSec)

        arr.display();                // Повторный вывод

        // Время окончания - начала операции (для измерения скорости выполнения)
        long time = System.currentTimeMillis() - startTime;
        System.out.println(time);
        */

    }  //
}  // Конец класса BubbleSortApp
////////////////////////////////////////////////////////////////