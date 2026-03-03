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

public class BT_SingleLinkedList {

    Node head = null;

    void add() {
        Random rd = new Random();
        Scanner s = new Scanner(System.in);
        int dem =20;
        System.out.println("Sinh danh sach cac phan tu: ");
        while (dem>0) {
            
            int x = rd.nextInt(100);
            if (x == 0) {
                break;
            } else {
                Node temp = new Node(x);
                if (head == null) {
                    head = temp;
                } else {
                    Node p = head;
                    while (p.next != null) {
                        p = p.next;
                    }
                    p.next = temp;
                }
            }
            dem--;
        }
    }

    void in() {
        Node p = head;
        while (p != null) {
            System.out.print(p);
            p = p.next;
        }
        System.out.println(" null");
    }

    int tongLe() {
        int kq = 0;
        Node p = head;
        if (head == null) {
            System.out.println("Danh sach rong!");
        }
        while (p != null) {
            if (p.data == 1 || (p.data % 2) != 0) {
                kq += p.data;
            }
            p = p.next;
        }
        return kq;
    }

    void xoaNodeKeCuoi() {
        Node p = head;
        if (head == null || head.next == null) {
            System.out.println("Khong the xoa!");
        }
        while (p.next.next.next != null) {
            p = p.next;
        }
        p.next = p.next.next;
    }

    void xoaNodeLe() {
    if (head == null) {
        System.out.println("Danh sach rong!");
        return;
    }
    while (head != null && head.data % 2 != 0) {
        head = head.next;
    }

    if (head == null) {
        System.out.println("Danh sach rong!");
        return;
    }
    Node p = head;
    while (p.next != null) {
        if (p.next.data % 2 != 0) {
            p.next = p.next.next;
        } else {
            p = p.next;
        }
    }
}


    int demDoanTangDan() {
        if (head == null) {
            System.out.println("Danh sach rong!");
            return 0;
        }

        int dem = 1;
        Node p = head;

        while (p.next != null) {
            if (p.data > p.next.data) {
                dem++;
            }
            p = p.next;
        }

        return dem;
    }
    void sapXepTangDan()
    {
        if(head==null || head.next==null)
        {
            return;
        }
        Node i, j;
        for(i=head;i.next!=null;i=i.next)
        {
            for(j=i.next;j!=null;j=j.next)
            {
                if(i.data > j.data)
                {
                    int temp = i.data;
                    i.data=j.data;
                    j.data=temp;
                }
            }
        }
    }
    void daoDanhSach()
    {
        Node truoc = null;
        Node sau = null;
        Node p =head;
        while(p!=null)
        {
            sau = p.next;
            p.next = truoc;
            truoc = p;
            p=sau;
        }
         head = truoc;
    }

    public static void main(String[] args) {
        BT_SingleLinkedList m = new BT_SingleLinkedList();
        m.add();
        m.in();
        System.out.println("Tong cac so le trong danh sach: " + m.tongLe());
        m.xoaNodeKeCuoi();
        System.out.println("Danh sach sau khi xoa not ke cuoi:");
        m.in();
        m.xoaNodeLe();
        System.out.println("Sau khi danh sach xoa cac node co gia tri le:");
        m.in();
        System.out.println("So doan tang dan trong danh sach la: " + m.demDoanTangDan());
        m.sapXepTangDan();
        System.out.println("Danh sach sau khi sap xep tang dan:");
        m.in();
        m.daoDanhSach();
        System.out.println("Danh sach sau khi dao:");
        m.in();
    }
}
