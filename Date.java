public class Date{
private int day;
private int month;
private int year;
public Date(int day, int month, int year){
	setDay(day);
	setMonth(month);
	setYear(year);
}
public Date(Date other){
	this.day=other.getDay();
	this.month=other.getMonth();
	this.year=other.getYear();
}	
public void setDay(int day){
	if(day>0 && day<=31){
		this.day=day;
	}
	else
		this.day=0;	
}
public void setMonth(int month){
		if(month>0 && month<=12){
			this.month=month;
		}
		else
			this.month=0;	
}
public void setYear(int year){
		if(year>0){
			this.year=year;
		}
		else
			this.year=0;	
}
public int getDay(){
	return day;
}
public int getMonth(){
	return month;
}
public int getYear(){
	return year;
}
public String toString(){
	String.format("%2d - %2d - %4d",day, month, year);
}
public boolean equals(Date d){
	return this.getDay()==d.getday() && this.getMonth()==d.getMonth() && this.getYear()==d.getYear();
}


}