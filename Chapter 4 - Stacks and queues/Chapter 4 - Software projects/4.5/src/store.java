import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

class Store extends JFrame {
    private Queue q1;
    private Queue q2;
    private Queue q3;
    private QueueDisplay qD1;
    private QueueDisplay qD2;
    private QueueDisplay qD3;
    private JLabel boxOffice1;
    private JLabel boxOffice2;
    private JLabel boxOffice3;
    private String path;
    //------------------------------------------------------------------------------------------------------------------
    {
        qD1 = new QueueDisplay(q1 = new Queue(5));
        qD2 = new QueueDisplay(q2 = new Queue(5));
        qD3 = new QueueDisplay(q3 = new Queue(5));
        path = "Chapter 4 - Stacks and queues/Chapter 4 - Software projects/4.5/Image/";
        boxOffice1 = new JLabel(new ImageIcon(path + "boxoffice2.png"));
        boxOffice2 = new JLabel(new ImageIcon(path + "boxoffice2.png"));
        boxOffice3 = new JLabel(new ImageIcon(path + "boxoffice2.png"));
    }
    //------------------------------------------------------------------------------------------------------------------
    public Store() {
        super("Store");
        setSize(1000, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.white);
        panel.setBounds(0, 0, getWidth(), 60);
        panel.add(qD1);
        panel.add(qD2);
        panel.add(qD3);

        JButton button = new JButton("Новый покупатель!");
        button.setBounds(getWidth() / 2 - 100, getHeight() - 100, 200, 40);
        button.addActionListener(new CustomerDistribution());

        boxOffice1.setBounds(getWidth() - 210, 50, 200, 200);
        boxOffice2.setBounds(getWidth() - 210, 270, 200, 200);
        boxOffice3.setBounds(getWidth() - 210, 490, 200, 200);

        getLayeredPane().add(boxOffice1);
        getLayeredPane().setLayer(boxOffice1, 1);
        getLayeredPane().add(boxOffice2);
        getLayeredPane().setLayer(boxOffice2, 3);
        getLayeredPane().add(boxOffice3);
        getLayeredPane().setLayer(boxOffice3, 5);

        add(button);
        add(panel);

        setVisible(true);
    }
    //------------------------------------------------------------------------------------------------------------------
    public void movePerson(Person person, int xf) {
        // Метод реализующий отдельный поток внутри, для движения покупателя к кассе
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                int xs = (int) person.getLocation().getX();
                int ys = (int) person.getLocation().getY();
                int yf = 0;
                if (person.queue.equals("q1")) yf = 180;
                if (person.queue.equals("q2")) yf = 400;
                if (person.queue.equals("q3")) yf = 620;

                person.setBounds(xs, ys, person.getWidth(), person.getHeight());
                repaint();

                while (xs != xf || ys != yf) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }

                    if (xs < xf)
                        xs += 1;
                    else if (xs > xf)
                        xs -= 1;

                    if (ys < yf)
                        ys += 1;
                    else if (ys > yf)
                        ys -= 1;

                    person.setBounds(xs, ys, person.getWidth(), person.getHeight());
                    repaint();
                    if (person.getLocation().x == getWidth() - person.getWidth() - 20 - 100)
                        person.pay();
                }
            }
        });
        thread.start();
    }
    //------------------------------------------------------------------------------------------------------------------
    public void removePerson(Person p) {
        getLayeredPane().remove(p);
        switch (p.queue) {
            case "q1" -> {
                q1.remove();
                qD1.removePerson();
            }
            case "q2" -> {
                q2.remove();
                qD2.removePerson();
            }
            case "q3" -> {
                q3.remove();
                qD3.removePerson();
            }
        }
        repaint();
        check(p);
    }
    // -----------------------------------------------------------------------------------------------------------------
    public void check(Person p) {
        // Проверка на соответствие покупателя своему месту, согласно количеству покупателей в очереди
        int count = 1;
        for (Component c : getLayeredPane().getComponents()) {
            if (c.getClass().equals(Person.class)) {
                Person per = (Person) c;
                if (per.queue.equals(p.queue)) {
                    if (per.getLocation().x != getWidth() - per.getWidth() - 20 - count * 100)
                        movePerson(per, getWidth() - per.getWidth() - 20 - count * 100);
                    count++;
                }
            }
        }
    }
    // -----------------------------------------------------------------------------------------------------------------
    /// Внутренний класс для распределения покупателей
    class CustomerDistribution implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (q1.size() < 5 || q2.size() < 5 || q3.size() < 5) {
                Person person = new Person();
                person.setBounds(10, getHeight() / 2 - person.getHeight() / 2, person.getWidth(), person.getHeight());
                getLayeredPane().add(person);

                if (q1.size() <= q2.size() && q1.size() <= q3.size()) {
                    getLayeredPane().setLayer(person, 2);
                    q1.insert(person);
                    qD1.addPerson();
                    person.queue = "q1";
                    movePerson(person, getWidth() - person.getWidth() - 20 - (q1.size() * 100));
                } else if (q2.size() < q1.size() && q2.size() <= q3.size()) {
                    getLayeredPane().setLayer(person, 4);
                    q2.insert(person);
                    qD2.addPerson();
                    person.queue = "q2";
                    movePerson(person, getWidth() - person.getWidth() - 20 - (q2.size() * 100));
                } else if (q3.size() < q1.size() && q3.size() < q2.size()) {
                    getLayeredPane().setLayer(person, 6);
                    q3.insert(person);
                    qD3.addPerson();
                    person.queue = "q3";
                    movePerson(person,getWidth() - person.getWidth() - 20 - (q3.size() * 100));
                }
            }
        }
    }
    /// Внутренний класс - покупатель
    class Person extends JComponent{
        private Image img;
        private int width;
        private int height;
        private int products;
        private String queue;
        //--------------------------------------------------------------------------------------------------------------
        {
            width = 100;
            height = 100;
            products = new Random().nextInt(25);
        }
        //--------------------------------------------------------------------------------------------------------------
        public Person() {
            setSize(width, height);
            img = new ImageIcon(path + "Smiley2.png").getImage();
        }
        //--------------------------------------------------------------------------------------------------------------
        public void pay() {
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    while (products > 0) {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        products -= 1;
                        repaint();
                    }
                    if (products == 0) {
                        removePerson(Person.this);
                    }
                }
            });
            thread.start();
        }
        //--------------------------------------------------------------------------------------------------------------
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2D = (Graphics2D) g;
            g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2D.drawImage(img, 0, 0, width, height, null);
            g2D.setStroke(new BasicStroke(2));
            g2D.drawOval(getWidth() - 35, 5, 30, 20);
            g2D.drawString(String.valueOf(products), getWidth() - 25, 20);
        }
        //--------------------------------------------------------------------------------------------------------------
    } // Конец класса Person

} // Конец класса Store
/// Визуальное отображение очереди (пока рассчитано только на 6 объектов)
class QueueDisplay extends JComponent {
    private int x;
    //------------------------------------------------------------------------------------------------------------------
    public QueueDisplay(Queue q) {
        setSize(300, 50);
        setPreferredSize(new Dimension(300, 50));
        x = getWidth() - 59;
    }
    //------------------------------------------------------------------------------------------------------------------
    public void addPerson() {
        if (getComponentCount() < 5) {
            JLabel label = new JLabel();
            label.setBackground(Color.orange);
            label.setBounds(x, 5, 50, 41);
            label.setOpaque(true);
            add(label);
            x -= 57;
            if (x > getWidth() - 59) x = getWidth() - 59;
        }
    }
    //------------------------------------------------------------------------------------------------------------------
    public void removePerson() {
        if (getComponentCount() > 0) {
            remove(getComponentCount() - 1);
            x += 57;
            repaint();
        }
    }
    //------------------------------------------------------------------------------------------------------------------
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2D = (Graphics2D) g;
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2D.setStroke(new BasicStroke(2));
        g2D.drawRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 10, 10);
    }
} // Конец класса QueueDisplay

class StoreApp {
    static void main() {
        SwingUtilities.invokeLater(Store::new);
    }
}
