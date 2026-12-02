public class new1 {

    public static class SegmentTree { // generally used for range questions
        int[] originalArray;

        int[] subTree;

        SegmentTree(int[] arr) {
            this.originalArray = arr;
            this.subTree = new int[arr.length * 4]; // thodi si extra space leke chlo --> as a safety measure when we don't have to worry ki kitne nodes rkhne hai
            buildMySegmentTree(0, 0, arr.length - 1); // 0th index pe yeh node hoga ---> [0-5]
        }

        public void buildMySegmentTree(int currIndex, int start, int end) {
            if (start == end) {
                subTree[currIndex] = originalArray[start];
                return;
            }

            int mid = (start + end) / 2;

            buildMySegmentTree(currIndex * 2 + 1, start, mid);
            buildMySegmentTree(currIndex * 2 + 2, mid + 1, end);

            subTree[currIndex] = subTree[currIndex * 2 + 1] + subTree[currIndex * 2 + 2];
        }

        public int query(int left, int right) {
            // ek if daaldo to check ki start and end ke andar hee hai na left and right wrna give the exception


            return calculateFromSegmentTree(0, 0, originalArray.length - 1, left, right);
        }

        public int calculateFromSegmentTree(int currIndex, int start, int end, int left, int right) {
            // first three args --> ki currIndex is representing the range of start to end and hmee 0,3 ke liye ans chhaiye which is represented by left and right

            // now solution

            // No overlap
            if (right < start || left > end) {
                return 0; // it is going out of bound
            }

            // complete overlap
            if (start >= left && end <= right) {
                return subTree[currIndex];
            }

            // kuch overlap hora hai
            int mid = (start + end) / 2;
            return calculateFromSegmentTree(2 * currIndex + 1, start, mid, left, right) + calculateFromSegmentTree(2 * currIndex + 2, mid + 1, end, left, right);


        }
        
        public void updateIndex(int index, int updatedValue) {
            originalArray[index]= updatedValue;
            
            reBuildMySegmentTree(0, 0, originalArray.length - 1, index);
        }
        
        public void reBuildMySegmentTree(int currIndex, int start, int end, int index) {
            // index representing jo bhi index ki value update krni hai
            
            if(start == end && start == index) {
                subTree[currIndex]= originalArray[index];
                return;
            }
            
            int mid= (start + end) / 2;
            
            if(index >= start && index <= mid) {
                reBuildMySegmentTree(2 * currIndex + 1, start, mid, index);
            }
            else {
                reBuildMySegmentTree(2 * currIndex + 2, mid + 1, end, index);
            }
            
            subTree[currIndex]= subTree[currIndex * 2 + 1] + subTree[currIndex * 2 + 2]; // at last parent ki value bhi toh calculate krenge na
            
            
            
            
            
        }
    }


    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        int[] arr = {
            1,
            2,
            3,
            4,
            5,
            6
        };
        SegmentTree segmentTree = new SegmentTree(arr);

        System.out.println(segmentTree.query(0, 3)); // 0th se 3th index ki range ka sum chahiye
        System.out.println(segmentTree.query(1, 4));
        System.out.println(segmentTree.query(3, 5));
        System.out.println(segmentTree.query(0, 5));
        
        segmentTree.updateIndex(0, 10);
        
        System.out.println(segmentTree.query(0, 3)); // 0th se 3th index ki range ka sum chahiye
        System.out.println(segmentTree.query(1, 4));
        System.out.println(segmentTree.query(3, 5));
        System.out.println(segmentTree.query(0, 5));

    }
    
}