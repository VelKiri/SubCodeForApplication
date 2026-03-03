package LinkedList;

import java.util.*;

class Node {

    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }

    Node(int x, Node t) {
        data = x;
        next = t;
    }

    public String toString() {
        return " " + data + " ->";
    }
}

public class SingleLinkedList {

    Node head = null;

    void add() {
    Scanner s = new Scanner(System.in);
    while (true) {
        System.out.print("Nhap phan tu <>0 vao danh sach: ");
        int x = s.nextInt();
        if (x == 0) {
            break;
        } else {
            Node newNode = new Node(x);
            if (head == null) {
                head = newNode; 
            } else {
                Node p = head;
                while (p.next != null) { 
                    p = p.next;
                }
                p.next = newNode; 
            }
        }
    }
}
    void in() {
        System.out.print("\nNoi dung danh sach:\n===>");
        Node p = head;
        while (p != null) {
            System.out.print(p);
            p = p.next;
        }
        System.out.print("null\n");
    }

    int dem() {
        int k = 0;
        Node p = head;
        while (p != null) {
            k++;
            p = p.next;

        }
        return k;
    }

    int tong() {
        int s = 0;
        Node p = head;
        while (p != null) {
            s += p.data;
            p = p.next;
        }
        return s;
    }

    int demle() {
        int l = 0;
        Node p = head;
        while (p != null) {
            if (p.data % 2 != 0) {
                l++;
                p = p.next;
            } else {
                p = p.next;
            }
        }
        return l;
    }

    int max() {
        Node p = head;
        int max = p.data;
        while (p != null) {
            if (max < p.data) {
                max = p.data;

            }
            p = p.next;
        }
        return max;
    }

    boolean timx(int x) {
        Node p = head;
        while (p != null) {
            if (x == p.data) {
                return true;
            }
            p = p.next;
        }
        return false;
    }

    void incuoi() {

        Node p = head;
        while (p.next != null) {
            p = p.next;
        }
        System.out.println("Not cuoi: " + p.data);
    }

    void swapFirstLast() {
        if (head == null || head.next == null) {
            return; // danh sách rỗng hoặc chỉ có 1 node
        }
        Node p = head;
        while (p.next != null) {
            p = p.next;
        }
        // p là node cuối
        int temp = head.data;
        head.data = p.data;
        p.data = temp;
    }

    void swapFirstSecond() {
        if (head == null || head.next == null) {
            return; // ít hơn 2 node
        }
        Node second = head.next;
        head.next = second.next;
        second.next = head;
        head = second;
    }

    void printKthNode(int k) {
        if (k <= 0) {
            System.out.println("Vi tri khong hop le!");
            return;
        }
        Node p = head;
        int count = 1;
        while (p != null && count < k) {
            p = p.next;
            count++;
        }
        if (p == null) {
            System.out.println("Khong co node thu " + k);
        } else {
            System.out.println("Gia tri node thu " + k + " la: " + p.data);
        }
    }

    public static void main(String[] args) {
        SingleLinkedList L = new SingleLinkedList();
        L.add();
        L.in();
        System.out.println("So not trong danh sach la: " + L.dem());
        System.out.println("Tong cac not: " + L.tong());
        System.out.println("So not le: " + L.demle());
        System.out.println("So lon nhat trong danh sach: " + L.max());
        if (L.timx(3) == true) {
            System.out.println("Phan tu ton tai trong danh sach!");
        } else {
            System.out.println("Khong tim thay!");
        }
        L.incuoi();
        System.out.println("XONG!");
    }
}
