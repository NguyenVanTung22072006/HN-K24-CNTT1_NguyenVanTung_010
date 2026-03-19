package src.Business;

import src.Entity.Team;
import java.util.ArrayList;
import java.util.List;

public class TeamBusiness {
    private List<Team> teams = new ArrayList<>();
    public void showList(){
        if (teams.isEmpty()) {
            System.out.println("Danh sách sinh vien rỗng");
            return;
        }
        System.out.printf("Mã Đội, Tên Lớp, Số lượng thành viên, Cân nặng trung bình của thành viên trong đội");
        teams.forEach(s -> System.out.printf("%-15s, %-15s, %-15s, %-15s",
                s.getTeamId(), s.getTeamName(), s.getMemberCount(), s.getAverageWeight()));

    }

    public void addTeam(Team team){
    }
}
