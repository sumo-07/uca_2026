public class dsu {

    void union(int a, int b) {
        int parentA = findParent(a);
        int parentB = findParent(b);

        if (parentA == parentB) {
            return; // No union required.
        }

        if (size[parentA] >= size[parentB]) {
            parent[parentB] = parentA;
            size[parentA] += size[parentB];
        } else {
            parent[parentA] = parentB;
            size[parentB] += size[parentA];
        }
    }

    int findParent(int a) {
        if (parent[a] == a) {
            return a;
        }
        int ultimateParent = findParent(parent[a]);
        parent[a] = ultimateParent;
        return ultimateParent;
    }

public void dsu1() {
        

    int N; // Number of Nodes Uniques

    parent[]  = new int[N];
    size[] = new int[N];

    for (int i = 0; i < N; i++) {
        parent[i] = i;
        size[i] = 1;
    }
        

}
}