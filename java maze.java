public class Main {
	public static int countPath(int n, int m, int i, int j) {
		if(i == n || j== m) {
			return 0;
		}
		if(i == n-1 && j == m-1){
			return 1;
		}
		
		int downPath = countPath(n,m,i+1,j);
		
		int rightPath = countPath(n,m,i,j+1);
		
		return downPath + rightPath;
	}
	public static void main(String[] args) {
		int total = countPath(3,3,0,0);
		System.out.print(total);
	}
}