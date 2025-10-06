public class student{
    private int id;
    private String name;
    private String program;

    public student(int id, String name, String program){
        this.id = id;
        this.name = name;
        this.program = program;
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
    public String getProgram() {
        return program;
    }
    public void setProgram(String program) {
        this.program = program;
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "Student(" + "id=" + id + ", name=" + name + ", program" + program +")"; 
    }

}