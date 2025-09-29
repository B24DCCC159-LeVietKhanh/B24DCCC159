interface EmailSender {
    void sendEmail();
}

interface Programmer {
    void code();
}

interface Salesperson {
    void sell();
}

class OfficeEmployee implements EmailSender {
    @Override
    public void sendEmail() {
        System.out.println("OfficeEmployee: Gửi email cho khách hàng.");
    }
}

class TechnicalEmployee implements EmailSender, Programmer {
    @Override
    public void sendEmail() {
        System.out.println("TechnicalEmployee: Gửi email báo cáo tiến độ.");
    }

    @Override
    public void code() {
        System.out.println("TechnicalEmployee: Viết code cho dự án.");
    }
}

class SalesEmployee implements EmailSender, Salesperson {
    @Override
    public void sendEmail() {
        System.out.println("SalesEmployee: Gửi email giới thiệu sản phẩm.");
    }

    @Override
    public void sell() {
        System.out.println("SalesEmployee: Bán sản phẩm cho khách hàng.");
    }
}

public class EmployeeManagementLT {  
    public static void main(String[] args) {
        OfficeEmployee office = new OfficeEmployee();
        office.sendEmail();

        System.out.println();

        TechnicalEmployee tech = new TechnicalEmployee();
        tech.sendEmail();
        tech.code();

        System.out.println();

        SalesEmployee sales = new SalesEmployee();
        sales.sendEmail();
        sales.sell();
    }
}