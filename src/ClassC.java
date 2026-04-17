public class ClassC {
 //Encapsulation

    private String  empName;
    private double empSal;
    private int empExp;

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setEmpSal(int empSal) {

        this.empSal = empSal;
    }

    public void setEmpExp(int empExp) {


        this.empExp = empExp;

    }

    public double getEmpSal() {
        if (this.empExp>=5){
           return this.empSal=this.empSal*1.3;
        }else {
            return this.empSal=this.empSal *1.15;

        }
    }

    public int getEmpExp() {
        return empExp;
    }

    public String getEmpName() {
        return empName;
    }
}
