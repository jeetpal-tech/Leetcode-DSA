class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length;
        int min=0, i=0, j=n-1;
        while(i<=j){
            if(people[i]+people[j]<=limit){
                i++;
            }j--;
            min++;
        }return min;
    }
}

