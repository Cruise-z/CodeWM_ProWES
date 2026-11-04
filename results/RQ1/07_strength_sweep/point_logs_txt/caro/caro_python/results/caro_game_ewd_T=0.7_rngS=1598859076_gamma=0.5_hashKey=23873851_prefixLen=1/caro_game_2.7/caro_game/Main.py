"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact nine-move
canonical sequence that results in a horizontal X win, then prints the final
game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Constructs a CaroGame with default 15x15 board and X as first player.
    Executes moves that result in a horizontal line of 5 X stones, ending
    with X winning on the 9th move.

    Returns:
        The game instance in its final state after the demo sequence.
    """
    # Initialize the game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move horizontal win sequence
    # Position: (7, 0) to (7, 4) for player X (horizontal line)
    # Position: (7, 5) for player O (blocking attempt)
    # Position: (7, 6) to (7, 8) for player X (continuing the line)
    # Position: (7, 9) for player O (blocking attempt)
    # Position: (7, 10) for player X (completing the 5-in-a-row)
    
    # Move 1: X at (7, 0)
    game.move(7, 0)
    
    # Move 2: O at (7, 5)  
    game.move(7, 5)
    
    # Move 3: X at (7, 1)
    game.move(7, 1)
    
    # Move 4: O at (7, 6)
    game.move(7, 6)
    
    # Move 5: X at (7, 2)
    game.move(7, 2)
    
    # Move 6: O at (7, 7)
    game.move(7, 7)
    
    # Move 7: X at (7, 3)
    game.move(7, 3)
    
    # Move 8: O at (7, 8)
    game.move(7, 8)
    
    # Move 9: X at (7, 4) - completes five in a row horizontally
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print final game status
    print(f"Status: {final_game.status().value}")