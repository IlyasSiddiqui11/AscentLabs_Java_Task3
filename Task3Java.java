import java.util.Arrays;
import java.util.List;

public class Task3Java {
    public static void main(String[] args) {
        List<Member> members = Arrays.asList(
                new President("Ava Patel"),
                new Treasurer("Noah Kim"),
                new Volunteer("Mia Garcia"),
                new Volunteer("Ethan Brown")
        );

        System.out.println("College Club Members");
        System.out.println("====================");
        for (Member member : members) {
            member.printSummary();
            System.out.println();
        }
    }

    private static abstract class Member {
        private final String name;

        Member(String name) {
            this.name = name;
        }

        abstract String getRole();

        abstract String getResponsibility();

        abstract String getPermissions();

        void printSummary() {
            System.out.println("Name: " + name);
            System.out.println("Role: " + getRole());
            System.out.println("Responsibility: " + getResponsibility());
            System.out.println("Permissions: " + getPermissions());
        }
    }

    private static class President extends Member {
        President(String name) {
            super(name);
        }

        @Override
        String getRole() {
            return "President";
        }

        @Override
        String getResponsibility() {
            return "Lead meetings and represent the club";
        }

        @Override
        String getPermissions() {
            return "Set meeting agendas, approve club decisions";
        }
    }

    private static class Treasurer extends Member {
        Treasurer(String name) {
            super(name);
        }

        @Override
        String getRole() {
            return "Treasurer";
        }

        @Override
        String getResponsibility() {
            return "Track the club budget and report expenses";
        }

        @Override
        String getPermissions() {
            return "View financial records, manage approved funds";
        }
    }

    private static class Volunteer extends Member {
        Volunteer(String name) {
            super(name);
        }

        @Override
        String getRole() {
            return "Volunteer";
        }

        @Override
        String getResponsibility() {
            return "Help organize events and club activities";
        }

        @Override
        String getPermissions() {
            return "Attend meetings, assist with events";
        }
    }
}
