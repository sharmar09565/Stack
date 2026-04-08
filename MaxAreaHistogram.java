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
                nsl[i] = i;
            }
            else{
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        // next smaller right
        s = new Stack<>();
        for(int i=arr.length-1;i<=0;i--){
            while (!s.empty() && arr[s.peek()]>=arr[i]) {
                s.pop();
            }
            if(s.empty()){
                nsr[i] = i;
            }
            else{
                nsr[i] = s.peek();
            }
            s.push(i);
        }
    }
    public static void main(String[] args) {
        int arr[] = {2,1,5,6,2,3};
    }
}
