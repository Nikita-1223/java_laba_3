public class LinkedList {

    public static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
        }
    }

    public static class SinglyLinkedList {
        Node head;

        public void addFirst(int data) {
            Node n = new Node(data);
            n.next = head;
            head = n;
        }

        public void addLast(int data) {
            Node n = new Node(data);
            if (head == null) {
                head = n;
                return;
            }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }

        public void removeFirst() {
            if (head == null) throw new IllegalStateException("Список пуст");
            head = head.next;
        }

        public void removeLast() {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head.next == null) {
                head = null;
                return;
            }
            Node cur = head;
            while (cur.next.next != null) cur = cur.next;
            cur.next = null;
        }

        public void remove(int data) {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head.data == data) {
                head = head.next;
                return;
            }
            Node cur = head;
            while (cur.next != null) {
                if (cur.next.data == data) {
                    cur.next = cur.next.next;
                    return;
                }
                cur = cur.next;
            }
            throw new IllegalStateException("Элемент не найден");
        }

        public boolean contains(int data) {
            Node cur = head;
            while (cur != null) {
                if (cur.data == data) return true;
                cur = cur.next;
            }
            return false;
        }

        public int size() {
            int count = 0;
            Node cur = head;
            while (cur != null) {
                count++;
                cur = cur.next;
            }
            return count;
        }

        public boolean isEmpty() {
            return head == null;
        }

        public void display() {
            System.out.print("[");
            Node cur = head;
            boolean first = true;
            while (cur != null) {
                if (!first) System.out.print(", ");
                System.out.print(cur.data);
                first = false;
                cur = cur.next;
            }
            System.out.println("]");
        }

        public void clear() {
            head = null;
        }
    }

    public static class DoublyLinkedList {
        Node head, tail;
        int size = 0;

        public void addFirst(int data) {
            Node n = new Node(data);
            if (head == null) head = tail = n;
            else {
                n.next = head;
                head.prev = n;
                head = n;
            }
            size++;
        }

        public void addLast(int data) {
            Node n = new Node(data);
            if (tail == null) head = tail = n;
            else {
                tail.next = n;
                n.prev = tail;
                tail = n;
            }
            size++;
        }

        public void removeFirst() {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head == tail) head = tail = null;
            else {
                head = head.next;
                head.prev = null;
            }
            size--;
        }

        public void removeLast() {
            if (tail == null) throw new IllegalStateException("Список пуст");
            if (head == tail) head = tail = null;
            else {
                tail = tail.prev;
                tail.next = null;
            }
            size--;
        }

        public void remove(int data) {
            if (head == null) throw new IllegalStateException("Список пуст");
            Node cur = head;
            while (cur != null) {
                if (cur.data == data) {
                    if (cur == head) removeFirst();
                    else if (cur == tail) removeLast();
                    else {
                        cur.prev.next = cur.next;
                        cur.next.prev = cur.prev;
                        size--;
                    }
                    return;
                }
                cur = cur.next;
            }
            throw new IllegalStateException("Элемент не найден");
        }

        public boolean contains(int data) {
            Node cur = head;
            while (cur != null) {
                if (cur.data == data) return true;
                cur = cur.next;
            }
            return false;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }

        public void display() {
            System.out.print("[");
            Node cur = head;
            boolean first = true;
            while (cur != null) {
                if (!first) System.out.print(", ");
                System.out.print(cur.data);
                first = false;
                cur = cur.next;
            }
            System.out.println("]");
        }

        public void clear() {
            head = tail = null;
            size = 0;
        }

        public void add(int index, int data) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException();
            if (index == 0) {
                addFirst(data);
                return;
            }
            if (index == size) {
                addLast(data);
                return;
            }
            Node cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            Node n = new Node(data);
            n.prev = cur.prev;
            n.next = cur;
            cur.prev.next = n;
            cur.prev = n;
            size++;
        }

        public void removeAt(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
            if (index == 0) {
                removeFirst();
                return;
            }
            if (index == size - 1) {
                removeLast();
                return;
            }
            Node cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            cur.prev.next = cur.next;
            cur.next.prev = cur.prev;
            size--;
        }

        public int get(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
            Node cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            return cur.data;
        }

        public void displayReverse() {
            System.out.print("[");
            Node cur = tail;
            boolean first = true;
            while (cur != null) {
                if (!first) System.out.print(", ");
                System.out.print(cur.data);
                first = false;
                cur = cur.prev;
            }
            System.out.println("]");
        }

        public int getFirst() { return head.data; }
        public int getLast() { return tail.data; }
    }

    public static class CircularLinkedList {
        Node head;
        Node tail;
        int size;

        public void addFirst(int data) {
            Node n = new Node(data);
            if (head == null) {
                head = tail = n;
                tail.next = head;
            } else {
                n.next = head;
                head = n;
                tail.next = head;
            }
            size++;
        }

        public void addLast(int data) {
            Node n = new Node(data);
            if (head == null) {
                head = tail = n;
                tail.next = head;
            } else {
                tail.next = n;
                tail = n;
                tail.next = head;
            }
            size++;
        }

        public void removeFirst() {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head == tail) head = tail = null;
            else {
                head = head.next;
                tail.next = head;
            }
            size--;
        }

        public void removeLast() {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head == tail) head = tail = null;
            else {
                Node cur = head;
                while (cur.next != tail) cur = cur.next;
                cur.next = head;
                tail = cur;
            }
            size--;
        }

        public void remove(int data) {
            if (head == null) throw new IllegalStateException("Список пуст");
            if (head.data == data) {
                removeFirst();
                return;
            }
            Node cur = head;
            while (cur.next != head) {
                if (cur.next.data == data) {
                    if (cur.next == tail) tail = cur;
                    cur.next = cur.next.next;
                    size--;
                    return;
                }
                cur = cur.next;
            }
            throw new IllegalStateException("Элемент не найден");
        }

        public boolean contains(int data) {
            if (head == null) return false;
            Node cur = head;
            do {
                if (cur.data == data) return true;
                cur = cur.next;
            } while (cur != head);
            return false;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }

        public void display() {
            System.out.print("[");
            if (head != null) {
                Node cur = head;
                boolean first = true;
                do {
                    if (!first) System.out.print(", ");
                    System.out.print(cur.data);
                    first = false;
                    cur = cur.next;
                } while (cur != head);
            }
            System.out.println("]");
        }

        public void clear() {
            head = tail = null;
            size = 0;
        }

        public void rotate() {
            if (head != null) {
                head = head.next;
                tail = tail.next;
            }
        }

        public boolean findCycle() {
            return true;
        }

        public boolean find(int data) {
            return contains(data);
        }

        public CircularLinkedList[] splitIntoTwo() {
            if (size < 2) throw new IllegalStateException("Список слишком мал");
            CircularLinkedList a = new CircularLinkedList();
            CircularLinkedList b = new CircularLinkedList();
            int half = size / 2;
            Node cur = head;
            for (int i = 0; i < half; i++) {
                a.addLast(cur.data);
                cur = cur.next;
            }
            for (int i = half; i < size; i++) {
                b.addLast(cur.data);
                cur = cur.next;
            }
            return new CircularLinkedList[]{a, b};
        }
    }

    public static void main(String[] args) {

        System.out.println("Односвязный список");
        SinglyLinkedList s = new SinglyLinkedList();
        s.addFirst(3);
        s.addFirst(2);
        s.addFirst(1);
        s.addLast(4);
        s.addLast(5);
        System.out.print("Список: ");
        s.display();

        s.removeFirst();
        System.out.print("После удаления первого: ");
        s.display();

        s.removeLast();
        System.out.print("После удаления последнего: ");
        s.display();

        s.addLast(5);
        s.addLast(6);
        s.addLast(7);
        System.out.print("Новый список: ");
        s.display();

        System.out.println("Размер: " + s.size());
        System.out.println("Пустой? " + s.isEmpty());
        System.out.println("Есть ли 6? " + s.contains(6));

        s.remove(6);
        System.out.print("После удаления 6: ");
        s.display();

        s.clear();
        System.out.println("После очистки, пустой? " + s.isEmpty());

        System.out.println("\nДвусвязный список");
        DoublyLinkedList d = new DoublyLinkedList();
        d.addFirst(10);
        d.addLast(20);
        d.addLast(30);
        System.out.print("Список: ");
        d.display();

        d.add(1, 15);
        System.out.print("После вставки 15 по индексу 1: ");
        d.display();

        d.removeAt(2);
        System.out.print("После удаления по индексу 2: ");
        d.display();

        System.out.println("Первый: " + d.getFirst());
        System.out.println("Последний: " + d.getLast());
        System.out.println("Элемент с индексом 1: " + d.get(1));

        System.out.print("В обратном порядке: ");
        d.displayReverse();

        System.out.println("\nЦиклический список");
        CircularLinkedList c = new CircularLinkedList();
        c.addLast(1);
        c.addLast(2);
        c.addLast(3);
        c.addLast(4);
        System.out.print("Список: ");
        c.display();

        c.rotate();
        System.out.print("После rotate: ");
        c.display();

        System.out.println("Найден цикл? " + c.findCycle());
        System.out.println("Есть ли 2? " + c.find(2));

        CircularLinkedList[] parts = c.splitIntoTwo();
        System.out.print("Первая половина: ");
        parts[0].display();
        System.out.print("Вторая половина: ");
        parts[1].display();
    }
}
