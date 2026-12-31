import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class FaceChatRegressionTest {
    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    private static User account(int number) {
        User u = new User("user" + number, 0, number, "display" + number,
                number % 2, "town" + number % 2, "campus" + number % 2);
        u.setMyFriends(new Tree(new TreeNode(u)));
        return u;
    }

    private static void deletion(int... numbers) {
        Tree tree = new Tree();
        User[] people = new User[numbers.length];
        for (int i = 0; i < numbers.length; ++i) {
            people[i] = account(numbers[i]);
            tree.addToTree(new TreeNode(people[i]));
        }
        check(tree.deleteFromTree(2), "delete failed");
        check(tree.findInTree(2) == null, "deleted key is still present");
        check(!tree.deleteFromTree(2), "deleted key removed twice");
        check(tree.getTreeSize(tree, tree.getRoot()) == numbers.length - 1, "incorrect size");
        for (User u : people) {
            int n = u.getAccountNumber();
            check(u.getID().equals("user" + n), "shared user was changed");
            if (n != 2) check(tree.findInTree(n).getUser() == u, "lost surviving user");
        }
    }

    private static void network() {
        User a = account(1), b = account(2), c = account(3), d = account(4);
        Tree accounts = new Tree();
        for (User u : new User[]{a, b, c, d}) accounts.addToTree(new TreeNode(u));
        Operator op = new Operator(a, accounts, new Scanner("2 3 2 4 1 yes 3 Campus 4 Town 5 1 no 3 5 4"));
        op.addAStranger(a, b);
        op.addAStranger(a, c);
        op.addAStranger(b, c);
        op.addAStranger(b, d);
        op.addAStranger(c, d);  // Two different paths to the same suggestion.
        Tree friends = a.getMyFriends();
        TreeNode me = friends.getRoot();
        check(op.sameHomeTown(me, new Tree()).isEmpty(), "empty search");
        check(op.sameHomeTown(me, friends).size() == 2, "hometown filter");
        check(op.sameWorkPlace(me, friends).size() == 2, "workplace filter");
        check(op.sameGender(me, friends).size() == 2, "gender filter");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(out)) {
            System.setOut(capture);
            op.showMainPage();
            String log = out.toString();
            check(log.contains("ID: user4") && log.indexOf("ID:") == log.lastIndexOf("ID:"),
                    "recommend only the new contact once");
            check(!log.contains("invalid") && log.contains("Posts are not implemented"),
                    "return from posts and log out");
            check(a.getName().equals("display1") && a.getWorkPlace().equals("Campus")
                    && a.getHometown().equals("Town"), "profile edit changed the wrong field");
            out.reset();
            op.showMutualFriends(a, b);
            check(out.toString().contains("ID: user3") &&
                    out.toString().indexOf("ID:") == out.toString().lastIndexOf("ID:"),
                    "mutual friends must exclude both endpoints");
            op.deleteAFriend(a, a);
            check(friends.getRoot() == me, "removed contact tree owner");
        } finally {
            System.setOut(original);
        }
        op.deleteAFriend(a, b);
        check(friends.findInTree(2) == null && b.getMyFriends().findInTree(1) == null,
                "removal must be reciprocal");
    }

    public static void main(String[] args) {
        deletion(2, 1, 3);
        deletion(9, 2, 1, 3);
        deletion(2, -1, 3, 1, 0);
        deletion(2, 1);
        deletion(2);
        network();
        System.out.println("FaceChat regression tests passed.");
    }
}
