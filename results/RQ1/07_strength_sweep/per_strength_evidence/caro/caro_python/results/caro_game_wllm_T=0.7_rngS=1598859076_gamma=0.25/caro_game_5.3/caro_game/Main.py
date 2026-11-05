"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
prints the final game status, and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    Returns:
        The final CaroGame instance after completing the demo.
    """
    # Construct game with default 15x15 board and Player.X going first
    game = CaroGame()
    
    # Canonical sequence: Player X places stones at positions 
    # (7, 3), (7, 4), (7, 5), (7, 6), (7, 7) forming a horizontal line
    # Player O tries to block but can't prevent win on X's 9th move
    
    # X's moves
    game.move(7, 3)  # Move 1
    game.move(6, 3)  # Move 2 (O)
    game.move(7, 4)  # Move 3
    game.move(6, 4)  # Move 4 (O)
    game.move(7, 5)  # Move 5
    game.move(6, 5)  # Move 6 (O)
    game.move(7, 6)  # Move 7
    game.move(6, 6)  # Move 8 (O)
    game.move(7, 7)  # Move 9 - X wins horizontally
    
    return game


if __name__ == "__main__":
    # Run the demo and get final state
    final_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {final_game.status().value}")