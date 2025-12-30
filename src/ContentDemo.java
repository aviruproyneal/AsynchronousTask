import java.util.ArrayList;
import java.util.List;
import java.time.Year;

public class ContentDemo {
    public static void main(String[] args) {
        List<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("Java Basics", 2023, 45, "HD"));
        items.add(new VideoLecture("OOP Advanced", 2024, 90, "4K"));
        items.add(new PodcastEpisode("Sundar Pichai: CEO of Google and Alphabet", 2025, 60, "Lex Fridman"));
        items.add(new PodcastEpisode("Dev Insights", 2023, 30, "Michael B. Paulson"));

        int currentYear = Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item + " | licenseCost=" + item.getLicenseCost(currentYear));
            if (item instanceof Downloadable) {
                Downloadable dl = (Downloadable) item;
                dl.download();
                System.out.println("Max downloads/day: " + dl.getMaxDownloadsPerDay());
            }
            System.out.println();
        }
    }
}