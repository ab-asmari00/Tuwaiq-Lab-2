void main() {

    // Abdullah Alasmari - Tuwaiq Academy Lab 2
  
    Scanner input = new Scanner(System.in);

    /*
    Question 1
     */

    String[] words = {"cat","dog","red","is","am"};
    int maxLength = words[0].length();
    for(String word : words)
        if(word.length() > maxLength)
            maxLength = word.length();

    for(String word : words)
        if(word.length() == maxLength)
            System.out.print(word + " ");

    System.out.println();

    /*
    Question 2
     */

    int[] numbers = {1,1,1,3,3,5};
    int countOf1 = 0, countOf3 = 0, countOf9 = 0;
    for(int num : numbers){
        if(num == 1)
            countOf1++;
        else if(num == 3)
            countOf3++;
        else if(num == 9)
            countOf9++;
    }
    System.out.println("3 occurs: " + countOf3 + " times");
    System.out.println("1 occurs: " + countOf1 + " times");
    System.out.println("9 occurs: " + countOf9 + " times");

    /*
    Question 3
     */

    int[] array = {1, 4, 17, 7, 25, 3, 100};
    int n = array.length;
    int k = 3;

    int temp;
    for(int i = 0; i < n - 1; i++)
        for(int j = 0; j < n - i - 1; j++)
            if(array[j] < array[j + 1]){
                temp = array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
            }

    for(int i = 0; i < k; i++)
        System.out.print(array[i] + " ");

    System.out.println();
    /*
    Question 4
     */

    int arrayQ4[] = {5, 4, 3, 2, 1};
    int nQ4 = arrayQ4.length;
    int tempQ4;

    for(int i = 0; i < nQ4 / 2; i++){
        tempQ4 = arrayQ4[i];
        arrayQ4[i] = arrayQ4[nQ4 - i - 1];
        arrayQ4[nQ4 - i - 1] = tempQ4;
    }

    for(int i = 0; i < nQ4; i++)
        System.out.print(arrayQ4[i] + " ");

    System.out.println();

    /*
    Question 5
     */

    int inputQ5;
    System.out.print("Enter the size of the array: ");
    int nQ5 = input.nextInt();
    int[] arrayQ5 = new int[nQ5];;
    do {
        System.out.println("==================================");
        System.out.println("1. Accept elements of an array");
        System.out.println("2. Display elements of an array");
        System.out.println("3. Search the element within array");
        System.out.println("4. Sort the array");
        System.out.println("5. To stop");
        System.out.println("==================================");
        System.out.print("Enter a choice: ");
        inputQ5 = input.nextInt();

        switch (inputQ5){
            case 1:
                for(int i = 0; i < nQ5; i++){
                    System.out.print("Enter element " + (i + 1) + " of the array: ");
                    arrayQ5[i] = input.nextInt();
                }
                break;
            case 2:
                for(int i : arrayQ5)
                    System.out.print(i + " ");
                System.out.println();
                break;
            case 3:
                System.out.print("Enter the element you want to search for: ");
                int element = input.nextInt();
                boolean found = false;
                for(int i = 0; i < nQ5; i++)
                    if(arrayQ5[i] == element){
                        System.out.println("The element " + element + " was found at index " + i);
                        found = true;
                    }

                if(!found)
                    System.out.println("Element not found");

                break;
            case 4:
                int tempQ5;
                for(int i = 0; i < nQ5 - 1; i++)
                    for(int j = 0; j < nQ5 - i - 1; j++)
                        if(arrayQ5[j] > arrayQ5[j + 1]){
                            tempQ5 = arrayQ5[j];
                            arrayQ5[j] = arrayQ5[j + 1];
                            arrayQ5[j + 1] = tempQ5;
                        }
            case 5:
                break;
            default:
                System.out.println("Wrong Input! try again");
        }
    } while(inputQ5 != 5);

    /*
    Question 6
     */

    System.out.print("Enter the minimum value of the range: ");
    int min = input.nextInt();

    System.out.print("Enter the maximum value of the range: ");
    int max = input.nextInt();

    System.out.print("Enter the number of random numbers to generate: ");
    int nQ6 = input.nextInt();

    System.out.print("Random numbers within the specified range: ");
    for(int i = 0; i < nQ6; i++){
        System.out.print(randomMinMax(min,max));
        if(i != nQ6 - 1)
            System.out.print(" - ");
    }

    System.out.println();
    input.nextLine();
    /*
    Question 7
     */

    System.out.print("Enter a password: ");
    String password = input.nextLine();

    int strength = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
    if(strength >= 8)
        System.out.println("Password is strong.");
    else if(strength >= 5)
        System.out.println("Password is moderately strong.");
    else
        System.out.println("Password is weak.");

    /*
    Question 8
     */

    System.out.print("Enter the number of Fibonacci terms to generate: ");
    int nQ8 = input.nextInt();

    System.out.println("Fibonacci sequence with " + nQ8 + " terms:");
    int x1 = 0, x2 = 1, next;
    for(int i = 1; i <= nQ8; i++){
        System.out.print(x1 + " " );
        next = x1 + x2;
        x1 = x2;
        x2 = next;
    }


}

public static int randomMinMax(int min, int max){
    Random random = new Random();
    return min + random.nextInt(max - min + 1);
}

public static int checkLength(String password){
    if(password.length() <= 5)
        return 0;
    else if(password.length() <= 7)
        return 2;
    else
        return 3;
}

public static int checkSpecialCharacters(String password){
    if(password.matches(".*[!@#$%^&*].*"))
        return 2;
    else
        return 0;
}

public static int checkUpperCaseLowerCase(String password){
    if(password.matches(".*[a-z].*") && password.matches(".*[A-Z].*"))
        return 3;
    else
        return 0;
}
