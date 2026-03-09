public class Lab{
	private String Id;
	private String universityName;
	private String departmentName;
	private String sectionName;
	private String labName;
	private int totalComputers;
	private int bookedComputers;
	private Date labDate;
	int cancelComputerBooked;
	static int counter=0;
	static final String ID_PREFIX="COMP-";
public Lab(String universityName){
	this("CUI","Generic","A","Default",0);
}
public Lab(String universityName, String departmentName, String sectionName, String labName, int totalComputers){
	this(universityName, departmentName, sectionName, labName, totalComputers, 0 , 0, "");
}
public Lab(String universityName, String departmentName, String sectionName, String labName, int totalComputers,int bookedComputers, Date labDate){
	this.Id=generateId();
	this.universityName=universityName;
	this.departmentName=departmentname;
	this.sectionName=sectionName;
	this.labName=labName;
	this.totalComputers=totalComputers;
	this.bookedComputers=bookedComputers;
	this.labDate=labDate;
}
public Lab(Lab other){
	this(other.universityName, other.departmentname, other.sectionName, other.labName, other.totalComputers, other.bookedComputers, new Date(other.labDate));
}
private static String generateId(){
	return ID_PREFIX + String.format("%s", counter++);
}
public static int totalObjectCreated(){
	return counter;
}
public void setUniversityName(String universityName){
	if(universityName==null || universityname.trim().empty()){
		this.universityName="Unknown";
	}else
		this.universityName=universityName.trim();
}
public void setDepartmentName(String departmentName){
	if(departmentName==null || departmentname.trim().empty()){
		this.departmentName="Generic";
	}else
		this.departmentName=departmentName.trim();
}
public void setSectionName(String sectionName){
	if(sectionName==null || sectionname.trim().empty()){
		this.sectionName="A";
	}else
		this.sectionName=sectionName.trim();
}
public void setLabName(String labName){
	if(labName==null || labname.trim().empty()){
		this.labName="Default";
	}else
		this.labName=labName.trim();
}
public void setTotalComputers(int totalComputers){
	if(toatlComputer>0)
		this.totalComputer=totalComputer;
	else
		this.totalComputer=0;
}
public void setBookedComputersComputers(int bookedComputers){
	if(bookedComputer>0)
		this.bookedComputer=bookedComputer;
	else
		this.bookedComputer=0;
}
public void setLabDate(Date labDate){
	this.labDate=labDate;
}


public String getUniversityName(){
	return universityName;
}
public String getDepartmentName(){
	return departmentName;
}
public String getSectionName(){
	return sectionName;
}
public String getLabName(){
	return labName;
}
public int getTotalComputers(){
	return totalComputers;
}
public int getBookedComputers(){
	return bookedComputers;
}
public Date getLabDate(){
	return labDate;
}
public int bookComputer(int count){
	bookedComputer=count-cancelComputerBooked;
	return bookedComputer;	
}
public int cancelBooking(int count){
	cancelComputerBooked=count;
	return cancelComputerBooked;	
}
public int avaialbleComputers(){
	int availableComputers= totalComputers-bookedComputers;
	return availableComputers;
} 

public boolean equals(Lab other){
	if(this.universityName.equals(other.universityName) && this.departmentName.equals(other.departmentName) && this.sectionName.equals(other.sectionName) && this.labName.equals(other.labName) && this.totalComputers==other.totalComputers && this.bookedComputers==other.bookedComputers && this.labDate.equals(other.labDate)){
		System.out.println("l1 and l3 are equal.");
		return true;
	}
	else{
		System.out.println("l1 and l3 are not equal.");
		return false;
	}
}

public String toString(){
	String.format("Lab ID %20s :, University Name %20s :, Department Name %20s :, Section Name %20s :, Lab Name %20s :, Total computers %20d :, Booked Computers %20d :, Available Computers %20d :, Scheduled Date %20s: ", Id, getUniversityName(), getDepartmentName(), getSectionName(), getLabName(), getTotalComputers(), getBookedComputers(), availableComputers, getLabDate()	);
}
}