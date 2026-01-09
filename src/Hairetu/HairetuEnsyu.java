package Hairetu;

public class HairetuEnsyu {

	public static void main(String[] args) {

		int ai[] = new int[6];

		ai[0] = 23;
		ai[1] = 25;
		ai[2] = 27;
		ai[3] = 29;
		ai[4] = 31;
		ai[5] = 99;

		for(int i = 0; i<ai.length; i++) {
			System.out.print(ai[i]+" ");
		}
		
		System.out.println();

		for(int kazu : ai) {
			System.out.print(kazu+" ");
		}
		
		String Nekoka[] = {"ライオン","ひょう","ねこ","とら"};
		System.out.println();
		System.out.print("ネコ科の動物"+":");
		for(String Neko : Nekoka) {
			System.out.print(Neko+" ");
		}
		
		
		int[] scores = {40,80,100,90,65};
		
		
		int sum = 0;
		for(int i = 0; i<scores.length; i++) {
			sum += scores[i];
		}
		
		int avg = sum /scores.length;
		
		System.out.println();
		System.out.println("合計点"+sum);
		System.out.println("平均点"+avg);

	}

}
