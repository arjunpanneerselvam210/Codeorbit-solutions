class Solution {
public:
    long long cnt=0;
    unordered_map<long long,long long>has;
    void rec(int u,long long x,vector<vector<pair<int,char>>>&adj){
        for(int i=0;i<adj[u].size();i++){
            auto[v,ch]=adj[u][i];
            int a=1<<(ch-'a');
            rec(v,a^x,adj);
        }
        cnt+=has[x];
        for(int i=0;i<26;i++)
         cnt=cnt+has[x^(1<<i)];
        has[x]++;
    }
    long long countPalindromePaths(vector<int>&n, string s) {
        vector<vector<pair<int,char>>>adj(n.size());
        for(int i=1;i<n.size();i++)
           adj[n[i]].push_back({i,s[i]});
        rec(0,0,adj);
        return cnt;
    }
};