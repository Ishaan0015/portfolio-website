import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PortfolioData {
    public static class Profile {
        String name;
        String role;
        String location;
        String email;
        String phone;
        String linkedin;
        List<String> skills;

        Profile(String name, String role, String location, String email, String phone, String linkedin, List<String> skills) {
            this.name = name;
            this.role = role;
            this.location = location;
            this.email = email;
            this.phone = phone;
            this.linkedin = linkedin;
            this.skills = skills;
        }
    }

    public static class Project {
        String title;
        String link;

        Project(String title, String link) {
            this.title = title;
            this.link = link;
        }
    }

    public static Profile getProfile() {
        return new Profile(
            "Ishaan Malhotra",
            "Web & Backend Developer Fresher",
            "Delhi, India",
            "ishaanmalhotra2002@gmail.com",
            "+91 9599226602",
            "https://www.linkedin.com/in/ishaan-malhotra-584a3a328",
            Arrays.asList(
                "HTML5",
                "CSS3",
                "JavaScript",
                "React.js",
                "Core Java",
                "OOP",
                "DSA",
                "REST API Concepts"
            )
        );
    }

    public static List<Project> getProjects() {
        List<Project> projects = new ArrayList<>();
        projects.add(new Project("CSS Tutorial Main Page", "../../Css Tutorial/index.html"));
        projects.add(new Project("Internal CSS Demo", "../../Css Tutorial/Internal Css.html"));
        projects.add(new Project("Demon Slayer Project", "../index.html"));
        projects.add(new Project("Anchor Tag Practice", "../Projects Html Table and Lists/Anchor tag.html"));
        projects.add(new Project("Feedback Form", "../Projects Html Table and Lists/feedback form.html"));
        projects.add(new Project("Input Tag Practice", "../Projects Html Table and Lists/input tag.html"));
        projects.add(new Project("List Elements Project", "../Projects Html Table and Lists/List.html"));
        projects.add(new Project("Table Basics", "../Projects Html Table and Lists/Table.html"));
        projects.add(new Project("Student Entry Table", "../Projects Html Table and Lists/Table for Student Entry.html"));
        projects.add(new Project("Product Purchase Table", "../Projects Html Table and Lists/Table for purchasing products.html"));
        projects.add(new Project("Video and Audio Embed", "../Projects Html Table and Lists/video and audio.html"));
        projects.add(new Project("Hello HTML Project", "../../Hello.html"));
        projects.add(new Project("Index HTML Practice", "../../Index.html"));
        return projects;
    }
}
