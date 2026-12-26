public class string2 {
    public static void main(String[] args) {
        
        String name = new String("Arjun");
        System.out.println(name);
        //take the first char in the string
        System.out.println(name.charAt(0));
        //return the lenght of the string.
        System.out.println(name.length());
        //to uppercase
        System.out.println(name.toUpperCase());
        //to lowercase
        System.out.println(name.toLowerCase());
        //checks weather the character or word in the string or not,return in true or false
        System.out.println(name.contains("j"));

        String a = "Hari pream";
        String b = "Hari pream";
        // checks the two strings are equal
        System.out.println(a.equals(b));

        String lang = "Programming";
        //use to slice the string.
        System.out.println(lang.substring(0,7));

        String text = "   Hello Java   ";
        //remove the extra spaces
        System.out.println(text.trim());
        // find the index of the character
        System.out.println(lang.indexOf('g'));

        String words = "Java,c++,c,python";
        String[] languages = words.split(",");
        // split the words by split method.
        for(String language : languages)
            System.out.println(language);
    }
}
