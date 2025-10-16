public class GithubUserActivity {
    public static void main(String[] args) {
        RequestApi requestApi = new RequestApi();

        if (args.length == 0) {
            System.out.println("Use: java GitHubActivity <username> ");
            return;
        }

        String command = args[0];

        System.out.println(requestApi.search(command));
    }
}