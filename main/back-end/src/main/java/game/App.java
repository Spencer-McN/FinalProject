package game;

import java.io.IOException;
import java.util.Map;
import fi.iki.elonen.NanoHTTPD;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

//the web server for the game
public class App extends NanoHTTPD {

    public static void main(String[] args) {
        try {
            //start the server
            new App();
        } catch (IOException ioe) {
            //error when can't start
            System.err.println("Couldn't start server:\n" + ioe);
        }
    }

    //the current game on server
    private Game game;

    //Jackson object that turns game state into JSON
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Start the server at :8080 port.
     * @throws IOException
     */
    //constructor 
    public App() throws IOException {
        super(8080);

        //the first game when it first boots up
        this.game = new Game();

        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("\nRunning!\n");
    }

    //the serve method called when server needs an address
    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();

        //map for all the parameters 
        Map<String, String> params = session.getParms();

        //handle each type of address request 
        if (uri.equals("/newgame")) {
            //replace game with a new one, controlling what type of game level it is
            this.game = new Game(params.get("level"));

        //handles move requests when player moves
        } else if (uri.equals("/move")) {
            // example /move?direction=UP
            //check if boost is enabled for moving more than one space
            boolean boost = "true".equals(params.get("boost"));
            //move the ship in specified direction, maybe with boost enabled
            this.game.move(params.get("dir"), boost);

        //fire a cannonball action
        } else if(uri.equals("/fire"))
        {
            //fire it in direction given
            this.game.fireCannon(params.get("dir"));
        }
        // Extract the view-specific data from the game and apply it to the template.
        //get all the data from the game and put it into a game state object
        GameState gameplay = GameState.forGame(game);

        //Jackson turns it into JSON here
        try {
            String json = mapper.writeValueAsString(gameplay);
            //then the JSON is sent back to the page
            return newFixedLengthResponse(Response.Status.OK, "application/json", json);

        
        } catch (JsonProcessingException e) {
            //something went wrong with Jackson 
            //send error message
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "text/plain", "Error processing JSON" + e.getMessage());
        }
    }

}