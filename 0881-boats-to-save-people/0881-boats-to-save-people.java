// class Solution {
//     public int numRescueBoats(int[] people, int limit) {
//         Arrays.sort(people);
//         int n=people.length;
//         int min=0, i=0, j=n-1;
//         while(i<=j){
//             if(people[i]+people[j]<=limit){
//                 i++;
//             }j--;
//             min++;
//         }return min;
//     }
// }

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        // counting sort: O(n + limit)
        int[] count = new int[limit + 1];
        for (int w : people) count[w]++;

        int idx = 0;
        for (int w = 1; w <= limit; w++) {
            while (count[w]-- > 0) {
                people[idx++] = w;
            }
        }

        // same two-pointer scan as before
        int left = 0, right = people.length - 1;
        int boats = 0;
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                left++;
            }
            right--;
            boats++;
        }
        return boats;
    }
}