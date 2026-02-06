package Test;

import DAO.PersonDAO;
import Entity.Person;
import Entity.Profile;

import java.util.Date;
import java.util.Random;

public class test {
    public static void main(String[] args) {

        PersonDAO personDAO = new PersonDAO();

        String[] firstNames = {
                "Nguyễn", "Trần", "Lê", "Phạm", "Hoàng",
                "Huỳnh", "Phan", "Vũ", "Đặng", "Bùi"
        };

        String[] middleNames = {
                "Văn", "Thị", "Hữu", "Minh", "Quang"
        };

        String[] lastNames = {
                "An", "Bình", "Cường", "Dũng", "Hà",
                "Hùng", "Khoa", "Long", "Nam", "Phúc"
        };

        Random random = new Random();

        for (int i = 1; i <= 30; i++) {

            // ---- tạo Person ----
            Person ps = new Person();

            String first = firstNames[random.nextInt(firstNames.length)];
            String middle = middleNames[random.nextInt(middleNames.length)];
            String last = lastNames[random.nextInt(lastNames.length)];

            String fullName = first + " " + middle + " " + last;

            ps.setName(last.toLowerCase() + i); // username
            ps.setFullName(fullName);

            // random ngày sinh (1995–2004)
            int year = 1995 + random.nextInt(10);
            ps.setDateOfBirth(new Date(year - 1900, random.nextInt(12), random.nextInt(28) + 1));

            // ---- tạo Profile ----
            Profile profile = new Profile();
            profile.setFullName(fullName);
            profile.setEmail(
                    last.toLowerCase() + i + "@gmail.com"
            );

            // ---- liên kết 2 chiều ----
            ps.setProfile(profile);
            profile.setUser(ps);

            // ---- save ----
            personDAO.Create(ps);
        }

        System.out.println("✅ Đã tạo 30 dữ liệu Person + Profile thực tế");
    }
}
