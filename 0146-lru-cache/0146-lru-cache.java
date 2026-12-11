class LRUCache {
    private class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] map = new Node[10001];
    private Node head = new Node(0, 0);
    private Node tail = new Node(0, 0);
    private int capacity;
    private int size = 0;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map[key];

        if (node == null) {
            return -1;
        }

        remove(node);
        addFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map[key];

        if (node != null) {
            node.value = value;
            remove(node);
            addFront(node);
            return;
        }

        node = new Node(key, value);
        map[key] = node;
        addFront(node);
        size++;

        if (size > capacity) {
            Node last = tail.prev;
            remove(last);
            map[last.key] = null;
            size--;
        }
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}