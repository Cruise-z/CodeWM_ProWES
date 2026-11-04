"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # on the first row (row 0), resulting in a win on the 9th move
    
    # Move 1: X at (0, 0)
    game.move(0, 0)
    
    # Move 2: O at (1, 0) 
    game.move(1, 0)
    
    # Move 3: X at (0, 1)
    game.move(0, 1)
    
    # Move 4: O at (2, 0)
    game.move(2, 0)
    
    # Move 5: X at (0, 2)
    game.move(0, 2)
    
    # Move 6: O at (3, 0)
    game.move(3, 0)
    
    # Move 7: X at (0, 3)
    game.move(0, 3)
    
    # Move 8: O at (4, 0)
    game.move(4, 0)
    
    # Move 9: X at (0, 4) - This completes a horizontal line of 5 X's
    game.move(0, 4)
    
    return game

if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")