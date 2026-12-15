/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    // set up game
    boolean play = true;
    while (play)
    {
      // get user command
      System.out.print("Enter command:");
      String input = UserInput.getLine().toLowerCase();

      // Move one space
      if (input.equals("right") || input.equals("r"))
      {
        px = m;
        py = 0;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("left") || input.equals("l"))
      {
        px = -m;
        py = 0;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("up") || input.equals("u"))
      {
        px = 0;
        py = -m;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("down") || input.equals("d"))
      {
        px = 0;
        py = m;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }

      // Jump two spaces
      else if (input.equals("jump") || input.equals("jr"))
      {
        px = m * 2;
        py = 0;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        px = -m * 2;
        py = 0;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        px = 0;
        py = -m * 2;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        px = 0;
        py = m * 2;
        int result = game.movePlayer(px, py);
        score += result;
        if (result == 0)
        {
          score++; // add a point
        }
      }

      // Pick up a prize
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }

      // Spring a trap
      else if (input.equals("spring") || input.equals("s"))
      {
        if (game.isTrap(0, 0))
        {
          score += game.springTrap(0, 0);
        }
        else
        {
          System.out.println("NO TRAP HERE");
          score -= 5; // lose points
        }
      }

      // Replay: show score and steps, then reset the board
      else if (input.equals("replay"))
      {
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
        score += game.replay();
      }

      // Quit: end the game
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }

      // Help: show all commands, score does not change
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("right (r), left (l), up (u), down (d)");
        System.out.println("jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("pickup (p), spring (s), replay, quit (q), help (?)");
      }

      // Invalid command: lose 5 points
      else
      {
        score -= 5;
        System.out.println("Invalid command. Type help to see the commands.");
      }

      // Show the score
      System.out.println("score=" + score);
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
