////////////////////////////////////////////////////////////////
class StackD {
    private int maxSize; // Размер массива
    private DequeMy stackDeque;
    //--------------------------------------------------------------
    public StackD(int s) // Конструктор
    {
        maxSize = s; // Определение размера стека
        stackDeque = new DequeMy(maxSize); // Создание массива
    }
    //--------------------------------------------------------------
    public void push(long j) // Размещение элемента на вершине стека
    {
        stackDeque.addLast(j); // Увеличение top, вставка элемента
    }
    //--------------------------------------------------------------
    public long pop() // Извлечение элемента с вершины стека
    {
        return stackDeque.removeLast(); // Извлечение элемента, уменьшение top
    }
    //--------------------------------------------------------------
    public long peek() // Чтение элемента с вершины стека
    {
        return stackDeque.peekLast();
    }
    //--------------------------------------------------------------
    public boolean isEmpty() // True, если стек пуст
    {
        return stackDeque.isEmpty();
    }
    //--------------------------------------------------------------
    public boolean isFull() // True, если стек полон
    {
        return stackDeque.isFull();
    }
//--------------------------------------------------------------
} // Конец класса StackX
////////////////////////////////////////////////////////////////
class StackDApp
{
    static void main() {
        StackD theStack = new StackD(10); // Создание нового стека
        theStack.push(20); // Занесение элементов в стек
        theStack.push(40);
        theStack.push(60);
        theStack.push(80);

        System.out.println(theStack.peek());

        while( !theStack.isEmpty() ) // Пока стек не станет пустым
        { // Удалить элемент из стека
            long value = theStack.pop();
            System.out.print(value); // Вывод содержимого
            System.out.print(" ");
        }
        System.out.println("");
    }
} // Конец класса StackApp
