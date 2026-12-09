int digitalRoot(int n) {
    if(n < 10)
        return n;
    int res = n % 10 + digitalRoot(n / 10);
    return res < 10 ? res : digitalRoot(res);
}