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
        for(out=1; out<nElems; out++)      // out - разделительный маркер
        {
            long temp = a[out];            // Скопировать помеченный элемент
            in = out;                      // Начать перемещения с out
            while(in>0 && a[in-1] >= temp) // Пока не найден меньший элемент
            {
                a[in] = a[in-1];            // Сдвинуть элемент вправо
                --in;                       // Перейти на одну позицию влево
            }
            a[in] = temp;                   // Вставить помеченный элемент
        }
    }
    // Программные проекты 3.2-------------------------------------
    public double median() {
        long[] copy = a.clone();
        double res;

        insertionSort();

        if (nElems % 2 == 0)
            res = (a[nElems / 2] + a[nElems / 2 - 1]) / (double) 2;
        else res = a[nElems/2];

        a = copy;
        return res;
    }
    // Программные проекты 3.3-------------------------------------
    public void noDups() {

        int startShift = -1;
        int shift = 0;
        int endShift = -1;
        int overallShift = 0;

        for (int i = 0; i < nElems - 1; i++) {
            // Если элементы равны (дубликаты)
            if (a[i] == a[i + 1]) {
                if (endShift != -1) { // Если дубликаты уже были и встретились новые
                    for (int j = startShift - shift + 1; j < endShift; j++) {
                        a[j - overallShift] = a[j + shift]; // Сдвигаем от второго элемента в последней серии дубликатов
                    }
                    overallShift += shift; // Общий сдвиг, для корректного подсчета дубликатов и уменьшения размера массива
                    endShift = -1; // Обнуление индекса окончания сдвига
                    shift = 0; // Обнуление последнего сдвига
                }

                startShift = i + 1; /* Устанавливает индекс начала сдвига,
                * далее будет использоваться с вычетом поправки shift - количество сдвигов (повторений элементов),
                * добавлением единицы - чтобы сдвиг шел не с первого элемента серии дубликатов, а со второго
                * и далее вычитается общий сдвиг (overallShift), созданный для корректного подсчета дубликатов */
                shift++; // Подсчет дубликатов (для сдвигов)

                if (i == nElems - 2) // Если достигнут предпоследний элемент массива
                    nElems -= overallShift + shift; // Устанавливаем новый размер массива (общий сдвиг + последний)
            }

            // Если элементы не равны и уже были дубликаты
            if (a[i] != a[i + 1] && startShift != -1) {
                if (i == nElems - 2) { // Если достигнут предпоследний элемент массива
                    for (int j = startShift - shift + 1; j < nElems - 1; j++)
                        a[j - overallShift] = a[j + shift]; // Сдвигаем от второго элемента в последней серии дубликатов
                    nElems -= overallShift + shift; // Устанавливаем новый размер массива (общий сдвиг + последний)
                }
                endShift = i + 1;// Устанавливает индекс предела для сдвига
            }
        }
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
        //arr.insert(99);
        //arr.insert(99);
        //arr.insert(99);
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        //arr.insert(55);
        //arr.insert(55);
        arr.insert(22);
        //arr.insert(22);
        //arr.insert(22);
        arr.insert(88);
        arr.insert(11);
        arr.insert(00);
        arr.insert(00);
        arr.insert(00);
        arr.insert(00);
        arr.insert(66);
        arr.insert(33);

//        for (int i = 0; i < new Random().nextInt(maxSize); i++) {
//            arr.insert(new Random().nextInt(maxSize));
//        }

        System.out.println(arr.median());

        arr.display();                // Вывод элементов
        arr.insertionSort();          // Сортировка методом вставки
        arr.display();                // Повторный вывод

        arr.noDups();
        arr.display();
    }
}
////////////////////////////////////////////////////////////////