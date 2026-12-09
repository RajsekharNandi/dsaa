class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>(); 
        for(int x : students){
            q.add(x);
        }
        int index = 0;
        int count  = 0;

        while(!q.isEmpty()){
            if(q.peek() == sandwiches[index])
            {
                q.poll();
                count = 0;
                index++;
            }
            else{
                q.add(q.poll());
                count++;
            }
            if(count == q.size()){
                break;
            }
        }
        return q.size();
    }
}
