import java.util.Random;

// insertSort.java
// Сортировка методом вставки
// Запуск программы: C>java InsertSortApp
//-------------------------------------------------------------
class ArrayIns
{
    private long[] a;                 // Ссылка на массив a
    private int nElems;               // Количество элементов данных
    //-------------------------------------------------------------
    public ArrayIns(int max)          // Конструктор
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
    public void insertionSort()
    {
        int in, out;
        int countCompare = 0;
        int countCopy = 0;
        for(out = 1; out < nElems; out++)     // out - разделительный маркер
        {
            long temp = a[out];               // Скопировать помеченный элемент
            in = out;                         // Начать перемещения с out
            countCompare++;
            //System.out.print("Сравнение: #" + countCompare + " " + temp + " =< " + a[in - 1] + " ");
            //System.out.println(a[in-1] >= temp ? "Да" : "Нет");
            while(in > 0 && a[in-1] >= temp) // Пока не найден меньший элемент
            {
                countCopy++;
                //System.out.print("Перестановка № " + countCopy);
                //System.out.println(" (" + a[in-1]  + " >= " + temp + ")");
                //System.out.println("До перестановки");
                //display();
                a[in] = a[in-1];            // Сдвинуть элемент вправо
                --in;                       // Перейти на одну позицию влево
                //System.out.println("После перестановки");
                //display();
            }
            a[in] = temp;                  // Вставить помеченный элемент
            //System.out.println("Копирование завершено, присваиваем temp");
            //display();
        }
        System.out.println("Сравнения: " + countCompare + "\nКопирования: " + countCopy);
    }
    //-------------------------------------------------------------
}  // Конец класса ArrayIns
////////////////////////////////////////////////////////////////
class InsertSortApp
{
    public static void main(String[] args)
    {
        int maxSize = 100;            // Размер массива
        ArrayIns arr;                 // Ссылка на массив
        arr = new ArrayIns(maxSize);  // Создание массива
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

        // Упражнения-------------------------------------------
        // Заполнение массива

        // Случайными числами
        for (int i = 0; i < maxSize; i++) {
            arr.insert(new Random().nextInt(maxSize - 1));
            //arr.insert((long) (Math.random() * (maxSize - 1)));
        }

        // Обратной сортировкой
//        for (int i = maxSize; i > 0; i--) {
//            arr.insert(i);
//        }

        // Прямая сортировка
//        for (int i = 1; i <= maxSize; i++) {
//            arr.insert(i);
//        }

        arr.display();                // Вывод элементов

        // Время начала операции (для измерения скорости выполнения)
        long startTime = System.currentTimeMillis();


        arr.insertionSort();          // Сортировка методом вставки 100 000 элементов
                                      // * при random заполнении(482 mSec)
                                      // * при обратной сортировке (933 mSec)
                                      // * уже отсортированный (0 mSec)

        arr.display();                // Повторный вывод

        // Время окончания - начала операции (для измерения скорости выполнения)
        long time = System.currentTimeMillis() - startTime;
        System.out.println(time);


//        arr.display();                // Вывод элементов
//        arr.insertionSort();          // Сортировка методом вставки
//        arr.display();                // Повторный вывод
    }
}
////////////////////////////////////////////////////////////////