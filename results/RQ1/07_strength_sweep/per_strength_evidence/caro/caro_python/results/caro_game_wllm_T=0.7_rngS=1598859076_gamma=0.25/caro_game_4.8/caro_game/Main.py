"""
Entry point for the Caro (Five-in-a-row) game.
This module executes a canonical nine-move demonstration,
culminating in a horizontal win for Player X,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Executes the canonical nine-move sequence that results in a horizontal win for Player X.
    
    Returns:
        The final state of the game after execution.
    """
    # Initialize game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical sequence: Player X places stones at positions that will form
    # a winning horizontal line on the 9th move
    
    # Move 1: X at (7, 3)
    game.move(7, 3)
    
    # Move 2: O at (7, 5) 
    game.move(7, 5)
    
    # Move 3: X at (7, 4)
    game.move(7, 4)
    
    # Move 4: O at (7, 6) 
    game.move(7, 6)
    
    # Move 5: X at (7, 2)
    game.move(7, 2)
    
    # Move 6: O at (7, 7) 
    game.move(7, 7)
    
    # Move 7: X at (7, 1)
    game.move(7, 1)
    
    # Move 8: O at (7, 8) 
    game.move(7, 8)
    
    # Move 9: X at (7, 0) - Creates a winning horizontal line from (7,0) to (7,4) 
    game.move(7, 0)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")