package strings;

public class SubStrings {
    public static void main(String[] args) {
        String s="code";
        int si;
        for(si=0;si<s.length();si++);
        {
            for(int ei=si+1;ei<=s.length();ei++){
                System.out.println(s.substring(si, ei));
            }
        }
    }
}
