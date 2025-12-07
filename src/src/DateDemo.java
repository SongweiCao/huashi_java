import com.boda.utils.Date;

public class DateDemo {
    public static void main(String[] args) {
        Date today = new Date();
        System.out.println(today.toString());
        Date birthday = new Date(1996, 11, 29);
        System.out.println(birthday.getYear() + "年" + (birthday.isLeapYear() ? "闰年" : "不是闰年"));
        System.out.println("你已出生" + birthday.between(today.getYear(), today.getMonth(), today.getDay()) + "天");
    }
}
