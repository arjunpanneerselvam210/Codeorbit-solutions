public static String solve(int N, int X, int[] A) {
    for (int value : A) if (value == X) return "YES";
    return "NO";
}