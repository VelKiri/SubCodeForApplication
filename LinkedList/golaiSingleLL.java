
package LinkedList;
import java.util.*;
class Node
{
    int data;
    Node next;
    Node(int x)
    {
        data =x;
        next = null;
    }
    Node(int x, Node t)
    {
        data =x;
        next = t;
    }
    public String toString()
    {
        return " "+data+" ->";
    }
}
public class golaiSingleLL {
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
        System.out.print(" null\n");
    }
    int demChan()
    {
        int dem =0;
        Node p = head;
        while(p!=null)
        {
            if(p.data%2==0)
            {
                dem++;
            }
            p=p.next;
        }
        return dem;
    }
    void inNodeKeCuoi()
    {
        if (head ==null || head.next ==null)
        {
            System.out.println("Khong co phan tu ke cuoi!");
        }else{
        Node p = head;
        while(p.next.next!=null)
        {
            p=p.next;
        }
        System.out.println("Node ke cuoi: "+p.data);
        }
    }
    void inNodeThuK(int x)
    {
        if(x<=0)
        {
            System.out.println("VI tri khong hop le!");
            return;
        }
        int dem =1;
        Node p = head;
        while(p!=null && dem<x)
        {
            p=p.next;
            dem++;
        }
        System.out.println("Node thu "+x+" la: "+p.data);
    }
    void daoDanhSach()
    {
        Node truoc = null;
        Node p = head;
        Node sau = null;
        while(p!=null)
        {
            sau = p.next; // lưu node tiếp theo
            p.next=truoc; // đảo chiều liên kết
            truoc = p;    // dịch prev lên current
            p=sau;        // dịch current lên next
        }
        head = truoc;
    }
    void sapXep() {
    if (head == null || head.next == null) {
        return; 
    }

    Node i, j;
    for (i = head; i.next != null; i = i.next) {
        for (j = i.next; j != null; j = j.next) {
            if (i.data > j.data) {
                int temp = i.data;
                i.data = j.data;
                j.data = temp;
            }
        }
    }
}
void chenXVaoNodeDau(int x)
{
    head = new Node(x,head);
}
    void chenXVaoNodeCuoi(int x)
    {
        Node p1 = new Node(x);
        if(head==null)
        {
            head =p1;
        }else
        {
            Node p = head;
            while(p.next!=null)
            {
                p=p.next;
            }
            p.next =p1;
        }
    }
    void chenK(int x, int k)
    {
        if(k<=0)
        {
            System.out.println("Vi tri khong hop le!");
            return;
        }
        Node p = new Node(x);
        if(k==1)
        {
            p.next=head;
            head =p;
            return;
        }
        Node p1 = head;
        int vt = 1;
        while(p1!=null && vt <k-1)
        {
            p1=p1.next;
            vt++;
        }
        if(p1==null)
        {
            System.out.println("Vi tri "+k+" khong hop le!");
        }else
        {
            p.next=p1.next;
            p1.next=p;
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        golaiSingleLL m = new golaiSingleLL();
        m.add();
        m.in();
        System.out.println("\nSo phan tu chan: "+m.demChan());
        m.inNodeKeCuoi();
        System.out.print("Nhap vi tri node can tim: ");
        int a=s.nextInt();
        m.inNodeThuK(a);
        m.daoDanhSach();
        System.out.println("Sau khi dao:");
        m.in();
        m.sapXep();
        System.out.println("Sau khi sap xep:");
        m.in();
        System.out.print("Nhap gia tri can chen vao node 1: ");
        int b =s.nextInt();
        m.chenXVaoNodeDau(b);
        m.in();
        System.out.print("Nhap gia tri can chen vao node cuoi: ");
        int c =s.nextInt();
        m.chenXVaoNodeCuoi(c);
        m.in();
        m.chenK(666, 3);
        m.in();
    }
}
