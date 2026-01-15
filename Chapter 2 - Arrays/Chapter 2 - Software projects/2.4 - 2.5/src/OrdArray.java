// orderedArray.java
// Работа с классом упорядоченного массива
// Запуск программы: C>java OrderedApp

import java.util.Random;

////////////////////////////////////////////////////////////////
class OrdArray
{
    private long[] a; // Ссылка на массив a
    private int nElems; // Количество элементов данных
    //-----------------------------------------------------------
    public OrdArray(int max) // Конструктор
    {
        a = new long[max]; // Создание массива
        nElems = 0;
    }
//-----------------------------------------------------------
public int size()
{ return nElems; }
    //-----------------------------------------------------------
    public int find(long searchKey) {// Двоичный поиск

        int lowerBound = 0;
        int upperBound = nElems - 1;
        int curIn = 0;
        while(lowerBound <= upperBound) {
            curIn = (lowerBound + upperBound) / 2;
            if (a[curIn] > searchKey)
                upperBound = curIn - 1; // В нижней половине
            else if (a[curIn] < searchKey)
                lowerBound = curIn + 1; // В верхней половине
            else
                return curIn;
        }
        // Task 2.4----------------------------------------------
        return searchKey > a[curIn] ? -(curIn + 1) : -curIn ; // Элемент не найден
        //-------------------------------------------------------
    }
    //-----------------------------------------------------------
    public void insert(long value) // Вставка элемента в массив
    {
        // Task 2.4----------------------------------------------
        int j = 0;
        if (nElems > 0) {
            j = find(value) > -1 ? find(value) : -find(value);
            for(int k = nElems; k > j; k--) // Перемещение последующих элементов
                a[k] = a[k-1];
        }
        a[j] = value; // Вставка
        nElems++; // Увеличение размера
        //-------------------------------------------------------
    }
    //-----------------------------------------------------------
    public boolean delete(long value)
    {
        int j = find(value);
        if(j < 0) // Найти не удалось
            return false;
        else // Элемент найден
        {
            for(int k = j; k < nElems; k++) // Перемещение последующих элементов
                a[k] = a[k+1];
            nElems--; // Уменьшение размера
            return true;
        }
    }
    //-----------------------------------------------------------
    public void display() // Вывод содержимого массива
    {
        for(int j = 0; j < nElems; j++) // Перебор всех элементов
            System.out.print(a[j] + " "); // Вывод текущего элемента
        System.out.println("");
    }
    // Программные проекты 2.5-------------------------------------
    public void marge(OrdArray arr1, OrdArray arr2) { // Task 2.5
        int maxLength = Math.min(arr1.size(), arr2.size());

        for (int i = 0; i < maxLength; i++)
                insert(Math.min(arr1.a[i], arr2.a[i]));
        if (arr1.size() > arr2.size()) {
            for (int i = maxLength; i < arr1.size(); i++)
                insert(arr1.a[i]);
        } else {
            for (int i = maxLength; i < arr2.size(); i++)
                insert(arr2.a[i]);
        }
    }
    //-----------------------------------------------------------
}
////////////////////////////////////////////////////////////////
class OrderedApp
{
    public static void main(String[] args)
    {
        int maxSize = 100; // Размер массива
        OrdArray arr; // Ссылка на массив
        arr = new OrdArray(maxSize); // Создание массива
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
        int searchKey = 22; // Поиск элемента
        if (arr.find(searchKey) > -1)
            System.out.println("Found " + searchKey);
        else
            System.out.println("Can't find " + searchKey);
        arr.display(); // Вывод содержимого
        arr.delete(00); // Удаление трех элементов
        arr.delete(55);
        arr.delete(99);
        arr.display(); // Повторный вывод

        arr.insert(22);
        arr.display();

        // Task 2.5----------------------------------------------
        OrdArray arr1 = new OrdArray(100);
        OrdArray arr2 = new OrdArray(100);
        OrdArray resulArr = new OrdArray(100);

        int size1 = new Random().nextInt(10);
        int size2 = new Random().nextInt(10);

        for (int i = 0; i < size1; i++)
            arr1.insert(new Random().nextInt(99));
        for (int i = 0; i < size2; i++)
            arr2.insert(new Random().nextInt(99));

        System.out.print("arr1: ");
        arr1.display();
        System.out.print("arr2: ");
        arr2.display();

        resulArr.marge(arr1, arr2);
        resulArr.display();
        //-----------------------------------------------------------
    }
} //Конец класса OrderedApp
////////////////////////////////////////////////////////////////
