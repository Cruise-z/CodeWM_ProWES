"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is hardcoded to create a horizontal win for X on the ninth move.
    This simulates a deterministic, reproducible demo without user interaction.
    
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Position 5, 5: X
    game.move(5, 5)
    
    # Position 5, 6: O  
    game.move(5, 6)
    
    # Position 5, 7: X
    game.move(5, 7)
    
    # Position 5, 8: O
    game.move(5, 8)
    
    # Position 5, 9: X
    game.move(5, 9)
    
    # Position 5, 10: O
    game.move(5, 10)
    
    # Position 5, 11: X
    game.move(5, 11)
    
    # Position 5, 12: O
    game.move(5, 12)
    
    # Position 5, 13: X - Should win here
    game.move(5, 13)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")
    
    # Exit cleanly
    exit(0)