public class LinkedList {
    Node head;

    public void addNode(int data) {
        Node newNode = new Node(data);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    Node mergeSort(Node h) {
        if (h == null || h.next == null)
            return h;

        Node middle = getMiddle(h);
        Node nextOfMiddle = middle.next;
        middle.next = null;

        Node left = mergeSort(h);
        Node right = mergeSort(nextOfMiddle);

        return sortedMerge(left, right);
    }

    Node sortedMerge(Node a, Node b) {
        Node result;
        if (a == null) return b;
        if (b == null) return a;

        if (a.data <= b.data) {
            result = a;
            result.next = sortedMerge(a.next, b);
        } else {
            result = b;
            result.next = sortedMerge(a, b.next);
        }
        return result;
    }

    Node getMiddle(Node h) {
        if (h == null) return h;
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }


    // Tampilkan isi list
    public void tampil(Node node) {
        while (node != null) {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println();
    }

    Node getTail(Node cur) {
        while (cur != null && cur.next != null)
            cur = cur.next;
        return cur;
    }

    // Partisi list berdasarkan pivot
    Node partition(Node head, Node end, Node[] newHead, Node[] newEnd) {
        Node pivot = end;
        Node prev = null, cur = head, tail = pivot;

        while (cur != pivot) {
            Node next = cur.next;
            if (cur.data < pivot.data) {
                if (newHead[0] == null) newHead[0] = cur;
                prev = cur;
            } else {
                if (prev != null) prev.next = cur.next;
                cur.next = null;
                tail.next = cur;
                tail = cur;
            }
            cur = next;
        }

        if (newHead[0] == null)
            newHead[0] = pivot;

        newEnd[0] = tail;
        return pivot;
    }

    Node quickSortRecur(Node head, Node end) {
        if (head == null || head == end) return head;

        Node[] newHead = new Node[1];
        Node[] newEnd = new Node[1];

        Node pivot = partition(head, end, newHead, newEnd);

        // Sort kiri
        if (newHead[0] != pivot) {
            Node temp = newHead[0];
            while (temp.next != pivot)
                temp = temp.next;
            temp.next = null;

            newHead[0] = quickSortRecur(newHead[0], temp);

            temp = getTail(newHead[0]);
            temp.next = pivot;
        }

        // Sort kanan
        pivot.next = quickSortRecur(pivot.next, newEnd[0]);
        return newHead[0];
    }

    public void quickSort() {
        Node end = getTail(head);
        head = quickSortRecur(head, end);
    }

    public Node linierSearch(int target) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == target) {
                System.out.println("Data yang anda cari : " + current.data);
                System.out.println("berada pada index = " + index);
                return current;
            }
            current = current.next;
            index++;
        }
        System.out.println("Angka yang kamu cari tidak tersedia");
        return null;
    }

    private Node getMiddleNode(Node start, Node end) {
        if (start == null) return null;

        Node slow = start;
        Node fast = start.next;

        while (fast != end) {
            fast = fast.next;
            if (fast != end) {
                slow = slow.next;
                fast = fast.next;
            }
        }
        return slow;
    }

    public Node binarySearch(int target) {
        Node start = head, end = null;
        int index = 0;
        do {
            Node mid = getMiddleNode(start, end);
            if (mid == null) return null;
            if (mid.data == target) {
                System.out.println("Data yang anda cari : " + mid.data);
                System.out.println("berada pada index = " + index);
                return mid;
            }
            else if (mid.data < target) start = mid.next;
            else end = mid;
            index++;
        }while (end == null || end != start);
        return null;
    }

    public void dispaly(Node h){
        Node current = h;
        int count = 0;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
            count++;
            if (count % 20 == 0 ) System.out.println();
        }

    }
}
