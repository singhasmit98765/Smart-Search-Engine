import java.util.*;

public class MiniGoogleSearchEngine {

    static ArrayList<Website> websites = new ArrayList<>();
    static ArrayList<String> searchHistory = new ArrayList<>();
    static HashMap<String, Integer> searchCount = new HashMap<>();

    static void loadData() {

        websites.add(new Website(
                "Learn Java",
                "www.learnjava.com",
                "Learn Java programming from basics.",
                "Education",
                "java programming oops coding",
                95));

        websites.add(new Website(
                "DSA Hub",
                "www.dsahub.com",
                "Data Structures and Algorithms tutorials.",
                "Education",
                "java dsa algorithms coding",
                90));

        websites.add(new Website(
                "Python World",
                "www.pythonworld.com",
                "Python and Machine Learning tutorials.",
                "Technology",
                "python ai machine learning",
                85));

        websites.add(new Website(
                "Coding Academy",
                "www.codingacademy.com",
                "Programming tutorials and coding practice.",
                "Programming",
                "java python programming dsa",
                98));

        websites.add(new Website(
                "Tech News",
                "www.technews.com",
                "Latest technology news and updates.",
                "Technology",
                "technology gadgets news ai",
                75));

        websites.add(new Website(
                "Cricket Zone",
                "www.cricketzone.com",
                "Latest cricket scores and news.",
                "Sports",
                "cricket sports ipl worldcup",
                88));

        websites.add(new Website(
                "Movie Hub",
                "www.moviehub.com",
                "Movies and entertainment updates.",
                "Entertainment",
                "movies cinema entertainment",
                82));

        websites.add(new Website(
                "Health Guide",
                "www.healthguide.com",
                "Health and fitness articles.",
                "Health",
                "health fitness gym wellness",
                80));
    }

    static void search(String query) {

        searchHistory.add(query);

        searchCount.put(
                query,
                searchCount.getOrDefault(query, 0) + 1);

        String[] words = query.toLowerCase().split("\\s+");

        ArrayList<Website> results = new ArrayList<>();

        for (Website site : websites) {

            int matches = 0;

            for (String word : words) {

                if (site.keywords.contains(word)) {
                    matches++;
                } else {

                    String[] keys = site.keywords.split("\\s+");

                    for (String k : keys) {

                        if (k.startsWith(word)) {
                            matches++;
                            break;
                        }
                    }
                }
            }

            if (matches > 0) {

                site.score = (matches * 30) + site.popularity;

                if (site.title.toLowerCase()
                        .contains(query.toLowerCase())) {
                    site.score += 50;
                }

                results.add(site);
            }
        }

        results.sort((a, b) -> b.score - a.score);

        if (results.isEmpty()) {

            System.out.println("\nNo Exact Results Found.");

            suggestKeywords();

            System.out.println("\nPopular Websites:");

            websites.stream()
                    .sorted((a, b) -> b.popularity - a.popularity)
                    .limit(3)
                    .forEach(site -> {

                        System.out.println("--------------------------------");
                        System.out.println("Title : " + site.title);
                        System.out.println("URL   : " + site.url);
                        System.out.println("About : " + site.description);
                    });

            return;
        }

        System.out.println("\n============== SEARCH RESULTS ==============");

        int rank = 1;

        for (Website site : results) {

            System.out.println("\nRank #" + rank++);
            System.out.println("Title       : " + site.title);
            System.out.println("Category    : " + site.category);
            System.out.println("URL         : " + site.url);
            System.out.println("Description : " + site.description);
            System.out.println("Popularity  : " + site.popularity);
            System.out.println("Rank Score  : " + site.score);
        }
    }

    static void addWebsite(Scanner sc) {

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("URL: ");
        String url = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Keywords: ");
        String keywords = sc.nextLine();

        System.out.print("Popularity Score: ");
        int popularity = Integer.parseInt(sc.nextLine());

        websites.add(new Website(
                title,
                url,
                description,
                category,
                keywords,
                popularity));

        System.out.println("Website Added Successfully.");
    }

    static void viewWebsites() {

        System.out.println("\n============= STORED WEBSITES =============");

        for (Website site : websites) {

            System.out.println("--------------------------------");
            System.out.println("Title      : " + site.title);
            System.out.println("Category   : " + site.category);
            System.out.println("URL        : " + site.url);
            System.out.println("Keywords   : " + site.keywords);
            System.out.println("Popularity : " + site.popularity);
        }
    }

    static void viewCategories() {

        HashSet<String> categories = new HashSet<>();

        for (Website site : websites) {
            categories.add(site.category);
        }

        System.out.println("\nAVAILABLE CATEGORIES\n");

        int i = 1;

        for (String c : categories) {
            System.out.println(i++ + ". " + c);
        }
    }

    static void searchByCategory(String category) {

        boolean found = false;

        System.out.println("\nCATEGORY : " + category);

        for (Website site : websites) {

            if (site.category.equalsIgnoreCase(category)) {

                found = true;

                System.out.println("--------------------------------");
                System.out.println("Title : " + site.title);
                System.out.println("URL   : " + site.url);
                System.out.println("About : " + site.description);
            }
        }

        if (!found) {
            System.out.println("No websites found.");
        }
    }

    static void showHistory() {

        System.out.println("\nSEARCH HISTORY");

        if (searchHistory.isEmpty()) {
            System.out.println("No Searches Yet.");
            return;
        }

        for (int i = 0; i < searchHistory.size(); i++) {
            System.out.println((i + 1) + ". " + searchHistory.get(i));
        }
    }

    static void showTrending() {

        System.out.println("\nTRENDING SEARCHES");

        searchCount.entrySet()
                .stream()
                .sorted((a, b) ->
                        b.getValue().compareTo(a.getValue()))
                .limit(5)
                .forEach(entry ->
                        System.out.println(
                                entry.getKey() + " -> "
                                        + entry.getValue()
                                        + " searches"));
    }

    static void showStatistics() {

        System.out.println("\nPROJECT STATISTICS");

        System.out.println("Total Websites : " + websites.size());
        System.out.println("Total Searches : " + searchHistory.size());
        System.out.println("Unique Searches : " + searchCount.size());
    }

    static void suggestKeywords() {

        HashSet<String> keywords = new HashSet<>();

        for (Website site : websites) {

            String[] words = site.keywords.split("\\s+");

            for (String word : words) {
                keywords.add(word);
            }
        }

        System.out.println("\nSuggested Topics:");

        int count = 1;

        for (String word : keywords) {

            System.out.println(count + ". " + word);

            if (++count > 10)
                break;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadData();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("      MINI GOOGLE SEARCH");
            System.out.println("=================================");
            System.out.println("1. Search");
            System.out.println("2. Add Website");
            System.out.println("3. View Websites");
            System.out.println("4. Search History");
            System.out.println("5. Trending Searches");
            System.out.println("6. Statistics");
            System.out.println("7. View Categories");
            System.out.println("8. Search By Category");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Google Search: ");
                    search(sc.nextLine());
                    break;

                case 2:
                    addWebsite(sc);
                    break;

                case 3:
                    viewWebsites();
                    break;

                case 4:
                    showHistory();
                    break;

                case 5:
                    showTrending();
                    break;

                case 6:
                    showStatistics();
                    break;

                case 7:
                    viewCategories();
                    break;

                case 8:
                    System.out.print("Enter Category: ");
                    searchByCategory(sc.nextLine());
                    break;

                case 9:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}