/*
 * Project: BakeBot
 * Authors: Alejandro, Eitidal, Ethan
 * Class: ITEC 2140
 * Professor: Park
 * Version: 1.1
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 * */





import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class bakeAgent {

    public static String respond(String userInput) {
        userInput = userInput.toLowerCase();

        // THINGS TO IMPROVE LATER:
        // - Add more baked goods
        // - Add ingredient search
        // - Add random baking tips
        // - Add baking temperatures and cook times

        if (userInput.contains("cookie")) {
            return "To make cookies, you will need flour, sugar, butter, and chocolate chips.<br> Baking tip: Chill the dough for 30 minutes before baking for thicker cookies.";
        } else if (userInput.contains("cake")) {
            return "To make a cake, you will need flour, sugar, eggs, butter, and baking powder.<br> Baking tip: Chill the cake before frosting.";
        } else if (userInput.contains("bread")) {
            return "To make bread, you will need flour, yeast, water, and salt.<br> Baking tip: Let the dough rise in a warm place for the best texture.";
        } else if (userInput.contains("brownie")) {
            return "To make brownie, you will need cocoa powder, oil, eggs, water, vanilla extract and powdered sugar.<br> Baking tip: Do not overbake because brownies should still be slightly soft in the center.";
        } else if (userInput.contains("pie")) {
            return "To make a pie, you will need a pie crust and your favorite filling.<br> Baking tip: Chill the pie crust before baking to help it stay flaky.";
        }

        // SPACE TO ADD NEW RECIPES:
       /*
       else if (userInput.contains("")) {
           return "";
       }
       */

        else {
            return "I can help with cookies, cakes, bread, and pies.";
        }
    }

    public static String getInstructions(String instruction) {
        instruction = instruction.toLowerCase();

        // THINGS TO IMPROVE LATER:
        // - Add full recipe instructions
        // - Add baking temperatures
        // - Add prep times
        // - Add difficulty ratings

        if (instruction.contains("cookies")) {
            return "how to";
        } else if (instruction.contains("cake")) {
            return "how";
        } else if (instruction.contains("bread")) {
            return "how";
        } else if (instruction.contains("brownie")) {
            return "how";
        } else if (instruction.contains("pie")) {
            return "how";
        }

        // SPACE TO ADD MORE INSTRUCTIONS:
       /*
       else if (instruction.contains("")) {
           return "";
       }
       */

        return "No instructions aviable";
    }

    public static void main(String[] args) throws IOException {

        // WEBSITE SERVER CODE
        // This replaces the Scanner version from the console program.
        // The website will run on localhost:8000

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/", (HttpExchange exchange) -> {

            // GET USER INPUT FROM WEBSITE SEARCH BAR

            String query = exchange.getRequestURI().getQuery();
            String question = "";

            // CHECK IF USER SEARCHED SOMETHING

            if (query != null && query.startsWith("recipe=")) {
                question = query.substring(7);

                // DECODE WEBSITE TEXT
                // Example:
                // chocolate%20cake -> chocolate cake

                question = URLDecoder.decode(question, StandardCharsets.UTF_8);
            }

            String answer = "";
            String instructions = "";

            // RUN THE ORIGINAL METHODS

            if (!question.equals("")) {
                answer = respond(question);
                instructions = getInstructions(question);
            }

            // WEBSITE HTML
            // This is what appears in the browser

            String html =
                    "<!DOCTYPE html>" +
                            "<html>" +
                            "<head>" +
                            "<title>BakeAgent</title>" +

                            // WEBSITE STYLE SECTION

                            "<style>" +
                            "body { " +
                            "font-family: Arial; " +
                            "background-color: #f7e6d0; " +
                            "text-align: center; " +
                            "padding: 40px; }" +

                            ".box { " +
                            "background: white; " +
                            "padding: 25px; " +
                            "border-radius: 15px; " +
                            "max-width: 600px; " +
                            "margin: auto; }" +

                            "input { " +
                            "padding: 10px; " +
                            "width: 70%; " +
                            "font-size: 16px; }" +

                            "button { " +
                            "padding: 10px 15px; " +
                            "font-size: 16px; }" +

                            ".answer { " +
                            "margin-top: 25px; " +
                            "background: #fff3e0; " +
                            "padding: 15px; " +
                            "border-radius: 10px; }" +

                            "</style>" +
                            "</head>" +

                            "<body>" +

                            "<div class='box'>" +

                            "<h1>Welcome to BakeAgent!</h1>" +
                            "<p>Ask me about a baked good.</p>" +

                            // WEBSITE SEARCH FORM

                            "<form method='get'>" +

                            "<input type='text' " +
                            "name='recipe' " +
                            "placeholder='cookies, cake, bread, brownie, pie'>" +

                            "<button type='submit'>Search</button>" +

                            "</form>";

            // DISPLAY RESULTS IF USER SEARCHED SOMETHING

            if (!question.equals("")) {

                html +=

                        "<div class='answer'>" +

                                "<h2>You searched for: " + question + "</h2>" +

                                "<p><b>BakeAgent:</b> " + answer + "</p>" +

                                "<h3>Recipe Instructions:</h3>" +

                                "<p>" + instructions + "</p>" +

                                "</div>";
            }

            html +=
                    "</div>" +
                            "</body>" +
                            "</html>";

            // SEND WEBSITE TO BROWSER

            exchange.sendResponseHeaders(200, html.getBytes().length);

            OutputStream output = exchange.getResponseBody();

            output.write(html.getBytes());

            output.close();
        });

        // START SERVER

        server.start();

        System.out.println("BakeAgent website running at:");
        System.out.println("http://localhost:8000");

        // THINGS TO IMPROVE LATER:
        // - Add pictures of baked goods
        // - Add multiple pages
        // - Add better CSS styling
        // - Add recipe cards
        // - Add user accounts
        // - Add dark mode
        // - Add favorite recipes
        // - Add a looping chatbot conversation
    }
}
