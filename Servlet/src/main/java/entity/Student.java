package entity;

public class Student {

    private int id;
    private String name;
    private String email;
    private String regd_no;
    private String domain;
    private String institute;

    public Student() {
    }

    public Student(int id, String name, String email,
                   String regd_no, String domain, String institute) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.regd_no = regd_no;
        this.domain = domain;
        this.institute = institute;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRegd_no() {
        return regd_no;
    }

    public void setRegd_no(String regd_no) {
        this.regd_no = regd_no;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getInstitute() {
        return institute;
    }

    public void setInstitute(String institute) {
        this.institute = institute;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", regd_no='" + regd_no + '\'' +
                ", domain='" + domain + '\'' +
                ", institute='" + institute + '\'' +
                '}';
    }
}