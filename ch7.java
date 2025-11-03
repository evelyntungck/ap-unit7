import java.util.Scanner;

public class ch7
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = {4, 9, 2, 7, 3};
        int maxIdx = indexOfMax(numbers);
        System.out.println("The largest element is: " + numbers[maxIdx]);
        System.out.println();

        System.out.print("Enter a positive integer to find lesser primes: ");
        int n = scanner.nextInt();
        boolean[] primes = sieve(n);
        System.out.println("Prime numbers less than " + n + ":");
        for (int i = 0; i < n; i++) {
            if (primes[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        System.out.print("Enter a number to check factors for: ");
        int num = scanner.nextInt();
        System.out.print("Elements in the array? ");
        int size = scanner.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        if (areFactors(num, arr)) {
            System.out.println("You got it!");
        } else {
            System.out.println("Oops! Try again next time!");
        }
        System.out.println();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (arePrimeFactors(number, arr)) {
            System.out.println("This is a prime number!");
        } else {
            System.out.println("Oops!");
        }
        System.out.println();

        String testString = "Welcome!";
        int[] histogram = letterHist(testString);
        for (int i = 0; i < histogram.length; i++) {
            if (histogram[i] > 0) {
                System.out.println((char)('a' + i) + ": " + histogram[i]);
            }
        }
        System.out.println();

        System.out.println(areAnagrams("stop", "pots"));  
        
        scanner.close();
    }

    public static int indexOfMax(int[] arr) {
        int maxIndex = 0;
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    
    public static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n];

        if (n > 0) isPrime[0] = false;
        if (n > 1) isPrime[1] = false;
        
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }
        
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        return isPrime;
    }

    public static boolean areFactors(int n, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) return false;
            if (n % arr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean arePrimeFactors(int n, int[] arr) {
        int product = 1;
        
        for (int x : arr) {
            if (x < 2) return false;
   
            boolean isPrime = true;
            for (int i = 2; i * i <= x; i++) {
                if (x % i == 0) {
                    isPrime = false;
                    break;  // No need to continue checking
                }
            }
            if (!isPrime) return false;
            
            product *= x;
        }
        return product == n;
    }

    public static int[] letterHist(String str) {
        int[] hist = new int[26];
        
        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                hist[ch - 'a']++;
            }
        }
        return hist;
    }

    public static boolean areAnagrams(String s1, String s2) {
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (c >= 'a' && c <= 'z') {
                freq1[c - 'a']++;
            } else if (c >= 'A' && c <= 'Z') {
                freq1[c - 'A']++;
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            if (c >= 'a' && c <= 'z') {
                freq2[c - 'a']++;
            } else if (c >= 'A' && c <= 'Z') {
                freq2[c - 'A']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }
}