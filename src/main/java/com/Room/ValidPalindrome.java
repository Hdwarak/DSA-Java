package com.Room;

public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        if(s.isEmpty())
            return true;

        String temp = s.toLowerCase();
        int i=0, n=s.length(), j=n-1;

        while (i < j)
        {
            if( !Character.isLetterOrDigit(temp.charAt(i)))
            {
                i++;
                continue;
            }
            else if( !Character.isLetterOrDigit(temp.charAt(j)))
            {
                j--;
                continue;
            }
            else if (temp.charAt(i) != temp.charAt(j))
                return false;
            i++;
            j--;

        }
        return true;

    }
}
/*
/Users/harikadwarakacharla/Library/Java/JavaVirtualMachines/openjdk-24.0.1/Contents/Home/bin/java -javaagent:/Applications/IntelliJ IDEA.app/Contents/lib/idea_rt.jar=52809 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath /Users/harikadwarakacharla/Documents/DSA/target/classes com.Room.Main
"A man, a plan, a canal: Panama" -> true
"racecar" -> true
"No lemon, no melon" -> true
"Hello, World!" -> false
"" -> true
"12321" -> true
"Not a palindrome" -> false

 */
