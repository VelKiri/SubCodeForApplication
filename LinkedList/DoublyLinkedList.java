package LinkedList;

import java.util.*;

class DNode {

    int data;
    DNode next, prev;

    DNode(int x) {
        data = x;
        next = prev = null;
    }

    DNode(int x, DNode t, DNode s) {
        data = x;
        if (t != null) {
            t.next = this;
        }
        if (s != null) {
            s.prev = this;
        }
    }

    public String toString() {
        return "<--" + data + "-.-.->";
    }
}

public class DoublyLinkedList {

    DNode head = null, tail = null;

    void nhap() {
        int x;
        Scanner s = new Scanner(System.in);
        head = tail = null;
        while (true) {
            System.out.print("Nhap x: ");
            x = s.nextInt();
            if (x == 0) {
                break;
            }
            DNode t = new DNode(x);
            if (head == null) {
                head = tail = t;

            } else {
                tail.next = t;
                t.prev = tail;
                tail = t;
            }
        }
    }

    void in() {
        System.out.println("Noi dung danh sach:");
        DNode p = head;
        while (p != null) {
            System.out.print(p);
            p = p.next;
            System.out.print("");
        }
    }

    int dem() {
        int k = 0;
        DNode p = head;
        while (p != null) {
            k++;
            p = p.next;

        }
        return k;
    }

    int demle() {
        int l = 0;
        DNode p = head;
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

    int tong() {
        int s = 0;
        DNode p = head;
        while (p != null) {
            s += p.data;
            p = p.next;
        }
        return s;
    }

    boolean timx(int x) {
        DNode p = head;
        while (p != null) {
            if (x == p.data) {
                return true;
            }
            p = p.next;
        }
        return false;
    }

    void dt_timx(int x) {
        DNode p = tail;
        while (p != null && p.data != x) {
            p = p.prev;
        }
        if (p == null) {
            System.out.println("Danh sach khong co " + x);
        } else {
            if (p.prev == null) {
                System.out.println("khong co node dung truoc " + x);

            } else {
                System.out.println("not dung truoc " + x + " la: " + p.prev.data);
            }
        }
    }

    void xoad() {
        if (head == null) {
            System.out.println("Danh sach rong!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    void xoac() {
        if(head==null)
        {
            System.out.println("Danh sach rong!");
        }else if(head==tail)
        {
            head=tail=null;
        } else
        {
            tail=tail.prev;
            tail.next=null;
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList L = new DoublyLinkedList();
        L.nhap();
        L.in();
        System.out.println("\nSo node trong danh sach: " + L.dem());
        System.out.println("So node le trong danh sach: " + L.demle());
        int x = 3;
        if (L.timx(x) == true) {
            System.out.println("Phan tu " + 3 + " ton tai trong danh sach!");
        } else {
            System.out.println("Khong tim thay!");
        }
        System.out.println("Tong cac not: " + L.tong());

        L.dt_timx(x);
        System.out.println("Xong!");
        L.xoad();
        System.out.println("Sau khi xoa node dau:");
        L.in();
        L.xoac();
        System.out.println("\nSau khi xoa node cuoi:");
        L.in();
        
    }
}
