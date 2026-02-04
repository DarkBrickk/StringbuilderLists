//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(){
    System.out.println(amocana1("..asd., qwerty"));
    System.out.println(amocana2("AbZ"));
    System.out.println(amocana3("Hello I am Giorgi"));
    System.out.println(amocana4("pdftkl", "pdftmkl"));
    System.out.println(amocana5("racec"));

    ArrayList<Integer> nums = new ArrayList<>(List.of(12, 13, 15));
    System.out.println(amocana1List(nums));

    ArrayList<String> words = new ArrayList<>(List.of("asd", "qwe", "asd", "hgj", "qwe"));
    amocana2List(words);
    System.out.println(words);

    ArrayList<String> asciiWords = new ArrayList<>(List.of("asd", "qwe", "zxc"));
    System.out.println(amocana3List(asciiWords));

    System.out.println(amocana4List("([])"));
    System.out.println(amocana4List("([)]"));

    LinkedList<Object> list = new LinkedList<>(List.of("r", "a", "c", "e", "c", "a", "r"));
    System.out.println(amocana5List(list));
}

public static String amocana1(String str) {
    StringBuilder result = new StringBuilder();
    StringBuilder word = new StringBuilder();
    char char1 = '\0';

    for (int i = 0; i < str.length(); i++) {
        char c = str.charAt(i);
        if (c == ' ' || c == '.' || c == ',') {
            if (word.length() > 0) {
                if (result.length() > 0) result.append(char1);
                result.append(word.reverse());
                word.setLength(0);
            }
            char1 = c;
        } else {
            word.append(c);
        }
    }

    if (word.length() > 0) {
        if (result.length() > 0) result.append(char1);
        result.append(word.reverse());
    }

    return result.toString();
}

public static String amocana2(String str) {
    StringBuilder sb = new StringBuilder();
    for (char c : str.toCharArray()) {
        if (c >= 'a' && c <= 'z') sb.append((char) ('a' + (c - 'a' + 3) % 26));
        else if (c >= 'A' && c <= 'Z') sb.append((char) ('A' + (c - 'A' + 3) % 26));
        else sb.append(c);
    }
    return sb.toString();
}

public static String amocana3(String str) {
    StringBuilder sb = new StringBuilder();
    for (char c : str.toCharArray()) {
        if (Character.isLowerCase(c)) sb.append(Character.toUpperCase(c));
        else if (Character.isUpperCase(c)) sb.append(Character.toLowerCase(c));
        else sb.append(c);
    }
    return sb.toString();
}

public static String amocana4(String str1, String str2) {
    int len = Math.min(str1.length(), str2.length());
    int i = 0;
    while (i < len && str1.charAt(i) == str2.charAt(i)) i++;
    return str1.substring(0, i);
}

public static int amocana5(String str) {
    int n = str.length();
    int[][] dp = new int[n][n];
    for (int g = 1; g < n; g++) {
        for (int l = 0, h = g; h < n; l++, h++) {
            dp[l][h] = (str.charAt(l) == str.charAt(h)) ? dp[l + 1][h - 1] : (Math.min(dp[l][h - 1], dp[l + 1][h]) + 1);
        }
    }
    return dp[0][n - 1];
}

public static int amocana1List(ArrayList<Integer> numbers) {
    int sum = 0;
    for (int n : numbers) sum += n;
    return sum;
}

public static void amocana2List(ArrayList<String> words) {
    ArrayList<String> temp = new ArrayList<>();
    for (String w : words) {
        if (!temp.contains(w)) temp.add(w);
    }
    words.clear();
    words.addAll(temp);
}

public static ArrayList<Integer> amocana3List(ArrayList<String> words) {
    ArrayList<Integer> arrayList = new ArrayList<>();
    for (String s : words) {
        int sum = 0;
        for (char c : s.toCharArray()) sum += c;
        arrayList.add(sum);
    }
    return arrayList;
}

public static boolean amocana4List(String str) {
    Stack<Character> s = new Stack<>();
    for (char c : str.toCharArray()) {
        if (c == '(' || c == '{' || c == '[') s.push(c);
        else {
            if (s.isEmpty()) return false;
            char open = s.pop();
            if (c == ')' && open != '(' || c == '}' && open != '{' || c == ']' && open != '[') return false;
        }
    }
    return s.isEmpty();
}

public static boolean amocana5List(LinkedList<Object> list) {
    int i = 0, j = list.size() - 1;
    while (i < j) {
        if (!list.get(i++).equals(list.get(j--))) return false;
    }
    return true;
}

