import java.util.Stack;

public class MaxAreaHistogram {
    public static int maxArea(int arr[]){
        int maxArea = 0;
        int nsl[] = new int[arr.length];    // next smaller left
        int nsr[] = new int[arr.length];

        // next smaller left
        Stack<Integer> s = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while (!s.empty() && arr[s.peek()]>=arr[i]) {
                s.pop();
            }
            if(s.empty()){
                nsl[i] = -1;
            }
            else{
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        // next smaller right
        s = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while (!s.empty() && arr[s.peek()]>=arr[i]) {
                s.pop();
            }
            if(s.empty()){
                nsr[i] = arr.length;
            }
            else{
                nsr[i] = s.peek();
            }
            s.push(i);
        }


        for(int i=0;i<arr.length;i++){
            int currArea = arr[i]*(nsr[i]-nsl[i]-1);      // currAr = height*width
            maxArea = Math.max(maxArea, currArea);
        }
        return maxArea;
    }
    public static void main(String[] args) {
        int arr[] = {2,1,5,6,2,3};

        System.out.println(maxArea(arr));
    }
}
