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
    // Программные проекты 3.6-------------------------------------
    public void insertionSort()
    {
        int in, out;
        int countCompare = 0;
        int countCopy = 0;

        // Программные проекты 3.6-------------------------------------
        int matchCounter = 0;
        for (int i = 0; i < nElems - 1; i++) {
            if (a[i] == a[i + 1]) {
                a[i] = -1;
                matchCounter++;
            }
        }
        //-------------------------------------------------------------

        for(out = 1; out < nElems; out++)     // out - разделительный маркер
        {
            long temp = a[out];               // Скопировать помеченный элемент
            in = out;                         // Начать перемещения с out

            countCompare++;

            System.out.print("Сравнение: #" + countCompare + " " + temp + " =< " + a[in - 1] + " ");
            System.out.println(a[in-1] >= temp ? "Да" : "Нет");

            // Программные проекты 3.6-------------------------------------
//            if (a[in] == a[in + 1] && in < nElems - 1) {
//                System.out.println("Равны " + a[in] + " == " + a[in + 1] + " (" + in + " and " + (in + 1) + ")");
//                for (int i = in; i < nElems - 1; i++) {
//                    System.out.println("Переставляем " + a[i] + " и " +  a[i + 1]);
//                    a[i] = a[i + 1];
//                }
//                nElems--;
//            }
            //-------------------------------------------------------------

            while(in > 0 && a[in-1] >= temp) // Пока не найден меньший элемент
            {
                countCopy++;
                System.out.print("Перестановка № " + countCopy);
                System.out.println(" (" + a[in-1]  + " >= " + temp + ")");
                System.out.println("До перестановки");
                display();

                a[in] = a[in-1];            // Сдвинуть элемент вправо
                --in;                       // Перейти на одну позицию влево

                System.out.println("После перестановки");
                display();
            }
            a[in] = temp;                  // Вставить помеченный элемент

            System.out.println("Копирование завершено, присваиваем temp");
            display();
            System.out.println();
        }

        // Программные проекты 3.6-------------------------------------
        for (int i = 0; i < nElems - matchCounter; i++)
            a[i] = a[i + matchCounter];
        nElems -= matchCounter;
        //-------------------------------------------------------------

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
        arr.insert(77);               // Вставка 10 элементов
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);
        arr.insert(22);
        arr.insert(22);
        arr.insert(88);
        arr.insert(88);
        arr.insert(11);
        arr.insert(00);
        arr.insert(66);
        arr.insert(33);

        arr.display();                // Вывод элементов
        arr.insertionSort();          // Сортировка методом вставки
        arr.display();                // Повторный вывод
    }
}
////////////////////////////////////////////////////////////////