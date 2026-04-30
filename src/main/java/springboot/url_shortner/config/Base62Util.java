package springboot.url_shortner.config;

public class Base62Util {
    private static final String CHARSET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String encode(long num){
        StringBuilder sb = new StringBuilder();
        while(num > 0){
            sb.append(CHARSET.charAt((int)(num%62)));
            num/=62;
        }
        return sb.reverse().toString();
    }
//    ✔ Use ID-based approach (best)
//👉 If interviewer asks:
//            “Can we generate from URL?”
//    Say:
//    Yes, we can use hashing techniques like MD5 or SHA-based encoding, but we must handle collisions and ensure uniqueness,
//    which makes ID-based approaches more reliable.

//    public static String encode(String url){
//        StringBuilder sb = new StringBuilder();
//        int len = url.length();
//        for(int i=0;i<len;i++){
//            char c = url.charAt(i);
//            sb.append(CHARSET.charAt((int)(c%62)));
//        }
//        return sb.reverse().toString();
//    }
}
