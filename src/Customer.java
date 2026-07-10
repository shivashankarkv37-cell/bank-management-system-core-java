public class Customer {
    String accName;
    int accNo;
    private int  amount;
    String ifscCode;
    String branch;

    // Default Constructor
    public Customer() {
    }
    public Customer(String accName, int accNo, int amount, String ifscCode, String branch) {
        this.accName = accName;
        this.accNo = accNo;
        this.amount = amount;
        this.ifscCode = ifscCode;
        this.branch = branch;
    }

    // Getter and Setter for accName
    public String getAccName() {
        return accName;
    }

    public void setAccName(String accName) {
        this.accName = accName;
    }

    // Getter and Setter for accNo
    public int getAccNo() {
        return accNo;
    }

    public void setAccNo(int accNo) {
        this.accNo = accNo;
    }

    // Getter and Setter for amount
    public int  getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    // Getter and Setter for ifscCode
    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    // Getter and Setter for branch
    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    // toString()
    @Override
    public String toString() {
        return "Account{" +
                "accName='" + accName + '\'' +
                ", accNo=" + accNo +
                ", amount=" + amount +
                ", ifscCode=" + ifscCode +
                ", branch='" + branch + '\'' +
                '}';
    }
}
