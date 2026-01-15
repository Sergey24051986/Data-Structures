// bubbleSort.java
// Пузырьковая сортировка
// Запуск программы: C>java BubbleSortApp

import java.util.Random;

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
        for(int j=0; j<nElems; j++)        // Для каждого элемента
            System.out.print(a[j] + " ");  // Вывод
        System.out.println("");
    }
    // Программные проекты 3.1-------------------------------------
    public void bubbleSort()
    {
        int outR, outL, in;
        for (outR = nElems - 1, outL = 0; outR - outL > 1; outR--, outL++) { // Внешние циклы
            for (in = outL; in < outR; in++)     // Внутренний цикл (до правого края)
                if (a[in] > a[in + 1])           // Порядок нарушен?
                    swap(in, in + 1);            // Поменять местами
            for (in = outR - 1; in > outL; in--) // Внутренний цикл (справа до левого края)
                if (a[in] < a[in - 1])           // Порядок нарушен?
                    swap(in, in - 1);            // Поменять местами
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
    public static void main(String[] args)
    {
        int maxSize = 20;            // Размер массива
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

        for (int i = 0; i < new Random().nextInt(maxSize); i++) {
            arr.insert(new Random().nextInt(maxSize));
        }

        arr.display();                // Вывод элементов
        arr.bubbleSort();             // Пузырьковая сортировка элементов
        arr.display();                // Повторный вывод
    }  //
}  // Конец класса BubbleSortApp
////////////////////////////////////////////////////////////////