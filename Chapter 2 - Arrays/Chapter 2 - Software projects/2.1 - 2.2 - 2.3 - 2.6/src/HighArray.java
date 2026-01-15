// highArray.java
// Класс массива с высокоуровневым интерфейсом
// Запуск программы: C>java HighArrayApp

////////////////////////////////////////////////////////////////
class HighArray {

    private long[] a; // Ссылка на массив a
    private int nElems; // Количество элементов в массиве

    //-----------------------------------------------------------
    public HighArray(int max) {// Конструктор

        a = new long[max]; // Создание массива
        nElems = 0; // Пока нет ни одного элемента
    }

    //-----------------------------------------------------------
    public boolean find(long searchKey) {
        // Поиск заданного значения
        int j;
        for (j = 0; j < nElems; j++) // Для каждого элемента
            if (a[j] == searchKey) // Значение найдено?
                break; // Да - выход из цикла
        if (j == nElems) // Достигнут последний элемент?
            return false; // Да
        else
            return true; // Нет
    }

    //-----------------------------------------------------------
    public void insert(long value) {// Вставка элемента в массив
        a[nElems] = value; // Собственно вставка
        nElems++; // Увеличение размера
    }

    //-----------------------------------------------------------
    public boolean delete(long value) {
        int j;
        for (j = 0; j < nElems; j++) // Поиск заданного значения
            if (value == a[j])
                break;
        if (j == nElems) // Найти не удалось
            return false;
        else {// Значение найдено
            for (int k = j; k < nElems; k++) // Сдвиг последующих элементов
                a[k] = a[k + 1];
            nElems--; // Уменьшение размера
            return true;
        }
    }

    //-----------------------------------------------------------
    public void display() {// Вывод содержимого массива
        for (int j = 0; j < nElems; j++) // Для каждого элемента
            System.out.print(a[j] + " "); // Вывод
        System.out.println("");
    }

    // Программные проекты 2.1-------------------------------------
    public long getMax() {
        //Возвращает наибольшее значение ключа в массиве или –1, если массив пуст
        long result = -1;

        for (int i = 0; i < nElems; i++)
            if (a[i] > result) result = a[i];
        return result;
    }

    // Программные проекты 2.2-------------------------------------
    public long removeMax() {
        //Удаляет и возвращает наибольшее значение ключа в массиве или –1, если массив пуст
        long max = getMax();
        delete(max);
        return max;
    }

    // Программные проекты 2.6-------------------------------------
    public void noDups() {
        for (int i = 0; i < nElems - 1; i++) {
            long alon = a[i];
            for (int j = i + 1; j < nElems; j++) {
                if (a[j] == alon) {
                    for (int k = j; k < nElems; k++) // Сдвиг последующих элементов
                        a[k] = a[k + 1];
                    nElems--; // Уменьшение размера
                }
            }
        }
    }

    //-----------------------------------------------------------
} // Конец класса HighArray
////////////////////////////////////////////////////////////////
class HighArrayApp
{
    public static void main(String[] args)
    {
        int maxSize = 100; // Размер массива
        HighArray arr; // Ссылка на массив
        arr = new HighArray(maxSize); // Создание массива
        arr.insert(77); // Вставка 10 элементов
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);
        arr.insert(88);
        arr.insert(11);
        arr.insert(00);
        arr.insert(66);
        arr.insert(33);
        arr.display(); // Вывод элементов
        int searchKey = 35; // Поиск элемента
        if (arr.find(searchKey))
            System.out.println("Found " + searchKey);
        else
            System.out.println("Can't find " + searchKey);
        arr.delete(00); // Удаление трех элементов
        arr.delete(55);
        arr.delete(99);
        arr.display(); // Повторный вывод
        System.out.println(arr.getMax());
        System.out.println(arr.removeMax());
        arr.display();

        arr.insert(77);
        arr.insert(44);
        arr.insert(22);
        arr.insert(11);

        // Программные проекты 2.3---------------------------------

//        long[] sortArr = new long[6];
//        for (int i = 5; i >= 0; i--)
//            sortArr[i] = arr.removeMax();
//        System.out.println(Arrays.toString(sortArr));


//        HighArray sortArr = new HighArray(100);
//        while (arr.getMax() != -1)
//            sortArr.insert(arr.removeMax());
//        sortArr.display();
//        sortArr.noDups();
//        sortArr.display();
        //-----------------------------------------------------------

        arr.display();
        arr.noDups();
        arr.display();
    }
} // Конец класса HighArrayApp
////////////////////////////////////////////////////////////////
