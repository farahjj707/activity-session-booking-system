package com.example.db_pro;

public class Department {

    private int idd;
    private String dtype;
    private String dname;
    private int numOfSession;

    public Department(int idd, String dtype, String dname, int numOfSession) {
        this.idd = idd;
        this.dtype = dtype;
        this.dname = dname;
        this.numOfSession = numOfSession;
    }

    public Department(String dtype, String dname, int numOfSession) {
        this.dtype = dtype;
        this.dname = dname;
        this.numOfSession = numOfSession;
    }

    public int getIdd() { return idd; }
    public void setIdd(int idd) { this.idd = idd; }

    public String getDtype() { return dtype; }
    public void setDtype(String dtype) { this.dtype = dtype; }

    public String getDname() { return dname; }
    public void setDname(String dname) { this.dname = dname; }

    public int getNumOfSession() { return numOfSession; }
    public void setNumOfSession(int numOfSession) { this.numOfSession = numOfSession; }

    @Override
    public String toString() {
        return dname + " (" + dtype + ")";
    }
}
