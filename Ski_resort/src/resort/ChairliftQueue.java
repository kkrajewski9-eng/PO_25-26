package resort;

public class ChairliftQueue {
    private class QueueElement {
        int skierId;
        int QueueArrivalTime;
        QueueElement next;

        public QueueElement(int skierId, int QueueArrivalTime) {
            this.skierId = skierId;
            this.QueueArrivalTime = QueueArrivalTime;
            this.next = null;
        }
    }

    private  QueueElement head;
    private  QueueElement tail;
    private int size;

    public ChairliftQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addSkier(int SkierNumber, int ArrivalTime) {
        QueueElement element = new QueueElement(SkierNumber, ArrivalTime);

        if(isEmpty()) {
            head = element;
            tail = element;
        }
        else {
            tail.next = element;
            tail = element;
        }
        size++;
    }

    public int getFirstSkier() {
        assert !isEmpty() : "Attempt at taking a skier from an empty queue";
        int FirstSkier = head.skierId;

        head = head.next;
        size--;

        if(head == null) {
            tail = null;
        }
        return FirstSkier;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }
}
