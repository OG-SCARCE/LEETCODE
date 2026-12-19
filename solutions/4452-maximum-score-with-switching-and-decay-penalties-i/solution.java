class Solution {
    class Line {
        long m, b;

        Line(long m, long b){
            this.m = m;
            this.b = b;
        }

        long get(long x){
            return m * x + b;
        }
    }
    class LiChao{
        Line[] tree;
        int n;

        LiChao(int n){
            this.n = n;
            tree = new Line[4 * n];
        }
        void add(Line line){
            add(line, 1, 0, n - 1);
        }
        void add(Line line, int node, int l, int r){
            if(tree[node] == null){
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            boolean left = line.get(l) > tree[node].get(l);
            boolean middle = line.get(mid) > tree[node].get(mid);

            if(middle){
                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if(l == r){
                return;
            }
            if(left != middle){
                add(line, node*2, l, mid);
            }else {
                add(line, node * 2 + 1, mid + 1, r);
            }
        }

        long query(int x){
            return query(x, 1, 0, n - 1);
        }

        long query(int x, int node, int l, int r){
            if(tree[node] == null) return Long.MIN_VALUE;

            long ans = tree[node].get(x);

            if(l == r) return ans;

            int mid = (l + r) / 2;

            if ( x <= mid){
                if (tree[node * 2] != null){
                    ans = Math.max(ans, query(x, node*2, l , mid));
                }
            } else {
                if(tree[node * 2 + 1] != null){
                    ans = Math.max(ans, query(x, node * 2 + 1, mid + 1, r));
                }
            }
            return ans;
        }
    }
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;

        long[][] prefix = new long[3][n + 1];

        for(int s = 0; s < 3; s++){
            for(int i = 0; i < n; i++){
                prefix[s][i + 1] = prefix[s][i] + events[i][s];
            }
        }
        LiChao[] hull = new LiChao[3];

        for (int s = 0; s < 3; s++){
            hull[s] = new LiChao(n);
        }

        long[] prev = new long[3];
        long[] curr = new long[3];

        for(int i = 0; i < n; i++){
            for(int s = 0; s < 3; s++){
                long base = 0;

                if(i > 0){
                    base = Long.MIN_VALUE;

                    for (int p = 0 ; p < 3; p++){
                        if(p != s){
                            base = Math.max(base, prev[p] - transitionCost[p][s]);
                        }
                    }
                }

                long d = decay[s];

                long m = d * i;

                long b = base - prefix[s][i] - d * i * (i - 1L) / 2;

                hull[s].add(new Line(m, b));

                long best = hull[s].query(i);

                curr[s] = prefix[s][i + 1] - d * i *(i + 1L) / 2 + best;
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return Math.max(prev[0], Math.max(prev[1], prev[2]));
    }
}
