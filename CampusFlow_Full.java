
import java.util.*;

// CampusFlow_Full.java
public class CampusFlow_Full {

    // BST
    static class BSTNode { int key; BSTNode l,r; BSTNode(int k){key=k;} }
    static BSTNode insert(BSTNode n,int k){ if(n==null)return new BSTNode(k); if(k<n.key)n.l=insert(n.l,k); else n.r=insert(n.r,k); return n; }

    // AVL
    static class AVLNode { int key,h=1; AVLNode l,r; AVLNode(int k){key=k;} }

    // Fenwick Tree
    static class Fenwick {
        int[] bit; Fenwick(int n){bit=new int[n+1];}
        void add(int i,int v){for(i++;i<bit.length;i+=i&-i)bit[i]+=v;}
        int sum(int i){int s=0;for(i++;i>0;i-=i&-i)s+=bit[i];return s;}
    }

    // Segment Tree
    static class SegmentTree {
        int[] st; int n;
        SegmentTree(int[] a){ n=a.length; st=new int[4*n]; build(1,0,n-1,a);}
        void build(int p,int l,int r,int[] a){ if(l==r){st[p]=a[l];return;} int m=(l+r)/2; build(p*2,l,m,a); build(p*2+1,m+1,r,a); st[p]=st[p*2]+st[p*2+1];}
    }

    // BFS DFS
    static void bfs(List<Integer>[] g,int s){
        boolean[] v=new boolean[g.length]; Queue<Integer> q=new LinkedList<>();
        v[s]=true;q.add(s);
        while(!q.isEmpty()){int u=q.poll(); System.out.print(u+" "); for(int x:g[u]) if(!v[x]){v[x]=true;q.add(x);}}
        System.out.println();
    }
    static void dfs(List<Integer>[] g,int u,boolean[] v){
        v[u]=true; System.out.print(u+" ");
        for(int x:g[u]) if(!v[x]) dfs(g,x,v);
    }

    // Dijkstra
    static void dijkstra(int[][] g,int src){
        int n=g.length; int[] d=new int[n]; boolean[] vis=new boolean[n];
        Arrays.fill(d,999999); d[src]=0;
        for(int i=0;i<n;i++){
            int u=-1;
            for(int j=0;j<n;j++) if(!vis[j]&&(u==-1||d[j]<d[u])) u=j;
            vis[u]=true;
            for(int v=0;v<n;v++) if(g[u][v]>0) d[v]=Math.min(d[v],d[u]+g[u][v]);
        }
        System.out.println("Dijkstra:"+Arrays.toString(d));
    }

    // Bellman Ford
    static void bellmanFord(int[][] edges,int V,int src){
        int[] d=new int[V]; Arrays.fill(d,999999); d[src]=0;
        for(int i=1;i<V;i++) for(int[] e:edges)
            if(d[e[0]]!=999999 && d[e[0]]+e[2]<d[e[1]]) d[e[1]]=d[e[0]]+e[2];
        System.out.println("BellmanFord:"+Arrays.toString(d));
    }

    // Floyd Warshall
    static void floyd(int[][] a){
        int n=a.length;
        for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++)
            a[i][j]=Math.min(a[i][j],a[i][k]+a[k][j]);
        System.out.println("FloydWarshall done");
    }

    // Sorting
    static void quickSort(int[] a,int l,int r){
        if(l>=r)return; int p=a[r],i=l;
        for(int j=l;j<r;j++) if(a[j]<=p){int t=a[i];a[i]=a[j];a[j]=t;i++;}
        int t=a[i];a[i]=a[r];a[r]=t;
        quickSort(a,l,i-1); quickSort(a,i+1,r);
    }
    static void heapSort(int[] a){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int x:a)pq.add(x);
        for(int i=0;i<a.length;i++)a[i]=pq.poll();
    }
    static void radixSort(int[] a){
        int m=Arrays.stream(a).max().getAsInt();
        for(int exp=1;m/exp>0;exp*=10){
            int[] out=new int[a.length],c=new int[10];
            for(int x:a)c[(x/exp)%10]++;
            for(int i=1;i<10;i++)c[i]+=c[i-1];
            for(int i=a.length-1;i>=0;i--) out[--c[(a[i]/exp)%10]]=a[i];
            System.arraycopy(out,0,a,0,a.length);
        }
    }

    // Activity Selection
    static void activity(int[] s,int[] e){
        int i=0; System.out.print("Activities: 0 ");
        for(int j=1;j<s.length;j++) if(s[j]>=e[i]){System.out.print(j+" "); i=j;}
        System.out.println();
    }

    // Knapsack
    static int knapsack(int W,int[] wt,int[] val,int n){
        int[][] dp=new int[n+1][W+1];
        for(int i=1;i<=n;i++) for(int w=1;w<=W;w++)
            dp[i][w]=(wt[i-1]<=w)?Math.max(val[i-1]+dp[i-1][w-wt[i-1]],dp[i-1][w]):dp[i-1][w];
        return dp[n][W];
    }

    // LIS
    static int lis(int[] a){
        int n=a.length,ans=1; int[] dp=new int[n]; Arrays.fill(dp,1);
        for(int i=1;i<n;i++) for(int j=0;j<i;j++) if(a[i]>a[j]) dp[i]=Math.max(dp[i],dp[j]+1);
        for(int x:dp) ans=Math.max(ans,x); return ans;
    }

    public static void main(String[] args){
        System.out.println("CampusFlow Full DSA Demo");
        BSTNode root=null; root=insert(root,10); root=insert(root,5);

        List<Integer>[] g=new ArrayList[5];
        for(int i=0;i<5;i++) g[i]=new ArrayList<>();
        g[0].add(1); g[1].add(2); g[2].add(3);
        bfs(g,0); dfs(g,0,new boolean[5]); System.out.println();

        int[][] mat={{0,2,1},{2,0,3},{1,3,0}};
        dijkstra(mat,0);

        int[][] edges={{0,1,2},{1,2,3},{0,2,5}};
        bellmanFord(edges,3,0);

        int[] arr={5,2,8,1,3};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

        System.out.println("Knapsack="+knapsack(5,new int[]{2,3,4},new int[]{4,5,6},3));
        System.out.println("LIS="+lis(new int[]{10,22,9,33,21,50}));
    }
}
