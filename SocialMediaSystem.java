
import java.util.ArrayList;
import java.util.Scanner;

class User {
    private String username;
    private String email;
    private ArrayList<Post> posts;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
        this.posts = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<Post> getPosts() {
        return posts;
    }

    public void createPost(String content) {
        Post post = new Post(this, content);
        posts.add(post);
        System.out.println("Post created successfully!");
    }

    public void displayProfile() {
        System.out.println("\nUsername: " + username);
        System.out.println("Email: " + email);
        System.out.println("Total Posts: " + posts.size());

        for (Post post : posts) {
            post.displayPost();
        }
    }
}

class Post {
    private User author;
    private String content;
    private int likes;
    private ArrayList<String> comments;

    public Post(User author, String content) {
        this.author = author;
        this.content = content;
        this.likes = 0;
        this.comments = new ArrayList<>();
    }

    public void likePost() {
        likes++;
        System.out.println("Post liked!");
    }

    public void addComment(String comment) {
        comments.add(comment);
        System.out.println("Comment added!");
    }

    public void displayPost() {
        System.out.println("\nPosted by: " + author.getUsername());
        System.out.println("Content: " + content);
        System.out.println("Likes: " + likes);
        System.out.println("Comments: " + comments);

    }
}

public class SocialMediaSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();

        while (true) {
            System.out.println("\n===== SOCIAL MEDIA SYSTEM =====");
            System.out.println("1. Register User");
            System.out.println("2. Create Post");
            System.out.println("3. View All Posts");
            System.out.println("4. Like Post");
            System.out.println("5. Add Comment");
            System.out.println("6. View User Profile");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter email: ");
                    String email = input.nextLine();

                    users.add(new User(username, email));
                    System.out.println("User registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String postUser = input.nextLine();

                    User selectedUser = findUser(users, postUser);

                    if (selectedUser != null) {
                        System.out.print("Enter post content: ");
                        String content = input.nextLine();
                        selectedUser.createPost(content);
                    } else {
                        System.out.println("User not found!");
                    }
                    break;

                case 3:
                    for (User user : users) {
                        for (Post post : user.getPosts()) {
                            post.displayPost();
                        }
                    }
                    break;

                case 4:
                    Post likePost = findPost(users, input);
                    if (likePost != null) {
                        likePost.likePost();
                    }
                    break;

                case 5:
                    Post commentPost = findPost(users, input);
                    if (commentPost != null) {
                        System.out.print("Enter comment: ");
                        String comment = input.nextLine();
                        commentPost.addComment(comment);
                    }
                    break;

                case 6:
                    System.out.print("Enter username: ");
                    String profileName = input.nextLine();

                    User profileUser = findUser(users, profileName);

                    if (profileUser != null) {
                        profileUser.displayProfile();
                    } else {
                        System.out.println("User not found!");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Social Media System!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static User findUser(ArrayList<User> users, String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    public static Post findPost(ArrayList<User> users, Scanner input) {
        System.out.print("Enter post owner's username: ");
        String username = input.nextLine();

        User user = findUser(users, username);

        if (user == null || user.getPosts().isEmpty()) {
            System.out.println("No posts found!");
            return null;
        }

        System.out.println("Select post:");

        for (int i = 0; i < user.getPosts().size(); i++) {
            System.out.println((i + 1) + ". " + user.getPosts().get(i).getClass().getSimpleName());
        }

        int index = input.nextInt();
        input.nextLine();

        if (index < 1 || index > user.getPosts().size()) {
            System.out.println("Invalid post number!");
            return null;
        }

        return user.getPosts().get(index - 1);
    }
}
