import java.util.*;
class Numbers{
	public static void main(String[] args){
		
		int n;
	}

		void readNumber(){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the number"+n);
			n = sc.nextInt();

		}
        void sqaure() {
		System.out.println("Square"+n*n);
        }
        void cube() {
            System.out.println("Cube of "+n+ "is" +n*n)
        }
		for(int i = 0;i*i<=n;i++) {
			if(i*i==n) {
				System.out.println("square root is"+i);
				break;
			}
			else{
				System.out.println("not a perfect sqaure");
			}

	}
	for	(int i = 0;i*i*i<=n;i++) {
		if(i*i*i==n) {
			System.out.println("cube root is"+i);
			break;
		} 
		else{
			System.out.println("not a perfect cube");
		}
	}	
}
}
