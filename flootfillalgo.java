class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        // code here
        
        Queue<int[]> q = new LinkedList<>();
        
        q.add(new int[]{sr,sc});
        
        int val =  image[sr][sc];
        image[sr][sc]= newColor;
        
        if (val == newColor) return image;

        
        while(!q.isEmpty()){
            int arr[] =  q.poll();
            int i = arr[0];
            int j = arr[1];
            
            if(i-1 >= 0 && image[i-1][j] == val){
                image[i-1][j] = newColor;
                q.add(new int[]{i-1,j});
            }
              if(j-1 >= 0 && image[i][j-1] == val){
                image[i][j-1] = newColor;
                q.add(new int[]{i,j-1});

            }
              if(i+1 < image.length && image[i+1][j] == val){
                image[i+1][j] = newColor;
                q.add(new int[]{i+1,j});

            }
              if(j+1 < image[0].length && image[i][j+1] == val){
                image[i][j+1] = newColor;
                q.add(new int[]{i,j+1});
//  cdfbdbfdk
            }
        }
        return image;
    }
}
