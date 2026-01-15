// bubbleSort.java
// Пузырьковая сортировка
// Запуск программы: C>java BubbleSortApp

////////////////////////////////////////////////////////////////
class ArrayBub {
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
        for (int j = 0; j < nElems; j++)       // Для каждого элемента
            System.out.print(a[j] + " ");  // Вывод
        System.out.println("");
    }

    // Программные проекты 3.4-------------------------------------
    public void oddEvenSort() {

        int n = 0;
        boolean flag = false;

        while (!flag) {
            flag = true;
            // Если циклы разделить на два и сделать четный и не четный, то выполняется чуть дольше
            for (int in = n % 2; in < nElems - 1; in += 2) {
                if (a[in] > a[in + 1]) {
                    swap(in, in + 1);
                    flag = false;
                }
            }
            n++;
        }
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
    public static void main(String[] args) throws InterruptedException {
        int maxSize = 100000;            // Размер массива
        ArrayBub arr;                 // Ссылка на массив
        arr = new ArrayBub(maxSize);  // Создание массива
        arr.insert(77);               // Вставка 10 элементов
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);
        arr.insert(88);
        arr.insert(11);
        arr.insert(00);
        arr.insert(66);
        arr.insert(33);

//        for (int i = 0; i < maxSize - 1; i++) {
//            arr.insert(new Random().nextInt(maxSize - 1));
//        }

        arr.display();                // Вывод элементов

        // Время начала операции (для измерения скорости выполнения)
        //long startTime = System.currentTimeMillis();

        arr.oddEvenSort();             // Пузырьковая сортировка элементов

        // Время окончания - начала операции (для измерения скорости выполнения)
        //long time = System.currentTimeMillis() - startTime;
        //System.out.println(time);

        arr.display();                // Повторный вывод
    }  //
}  // Конец класса BubbleSortApp
////////////////////////////////////////////////////////////////