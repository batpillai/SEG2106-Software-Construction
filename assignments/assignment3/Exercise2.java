import java.io.*;
import java.util.*;

public class Parser {
    private List<String> tokens;
    private int index;
    private String currentToken;

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("ERROR");
            return;
        }
        try {
            List<String> tokens = readTokens(args[0]);
            tokens.add("$"); // Add end marker
            Parser parser = new Parser(tokens);
            boolean success = parser.parse();
            System.out.println(success ? "SUCCESS" : "ERROR");
        } catch (IOException e) {
            System.out.println("ERROR");
        }
    }

    private static List<String> readTokens(String filename) throws IOException {
        List<String> tokens = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                tokens.add(line.trim());
            }
        }
        return tokens;
    }

    public Parser(List<String> tokens) {
        this.tokens = tokens;
        this.index = 0;
        advance();
    }

    private void advance() {
        if (index < tokens.size()) {
            currentToken = tokens.get(index++);
        } else {
            currentToken = null;
        }
    }

    private boolean match(String expected) {
        if (currentToken != null && currentToken.equals(expected)) {
            advance();
            return true;
        }
        return false;
    }

    public boolean parse() {
        return program() && match("$");
    }

    private boolean program() {
        return match("{") && statement_list() && match("}");
    }

    private boolean statement_list() {
        return statement() && match(";") && statement_list_tail();
    }

    private boolean statement_list_tail() {
        if ("call".equals(currentToken) || "compute".equals(currentToken)) {
            return statement_list();
        }
        return true; // ε
    }

    private boolean statement() {
        if (match("call")) {
            return match(":") && procedure_call();
        } else if (match("compute")) {
            return match(":") && expression();
        }
        return false;
    }

    private boolean procedure_call() {
        return match("id") && match("(") && parameters() && match(")");
    }

    private boolean parameters() {
        return factor() && parameters_tail();
    }

    private boolean parameters_tail() {
        if (match(",")) {
            return parameters();
        }
        return true; // ε
    }

    private boolean expression() {
        return match("id") && match("=") && factor() && expr_tail();
    }

    private boolean expr_tail() {
        if (match("+") || match("-")) {
            return factor();
        }
        return true; // ε
    }

    private boolean factor() {
        return match("id") || match("num");
    }
}