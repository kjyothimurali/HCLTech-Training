package com.cvr;
import java.util.HashSet;
import java.util.Set;
class Participant {
    private int id;
    private String name;
    private long pno;
    public Participant(int id, String name, long pno) {
        this.id = id;
        this.name = name;
        this.pno = pno;
    }
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Participant))
            return false;

        Participant p = (Participant) obj;

        return this.id == p.id &&
            this.name.equals(p.name) &&
            this.pno == p.pno;
    }
    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name, pno);
    }
    @Override
    public String toString(){
        return id+" "+name+" "+pno;
    }
}
public class FindCommonPeople {
    public static void main(String[] args) {
        Participant p1=new Participant(1,"p1",95487474);
        Participant p2=new Participant(1,"p1",95487474);
        Participant p3=new Participant(1,"p1",95487474);
        Participant p4=new Participant(1,"p1",95487474);
        Participant p5=new Participant(1,"p1",95487474);
        Participant p6=new Participant(1,"p1",95487474);
        Set<Participant> event1 = new HashSet<>();
        Set<Participant> event2 = new HashSet<>();
        event1.add(p1);
        event1.add(p2);
        event1.add(p3);
        event2.add(p4);
        event2.add(p5);
        event2.add(p6);
        
        System.out.println("Common Participants:");
        event1.retainAll(event2);
        System.out.println(event1);
    }
}