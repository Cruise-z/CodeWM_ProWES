"""
Entry point for the Caro (Five-in-a-row) game.
This module executes a deterministic canonical nine-move sequence 
to demonstrate a horizontal win by Player X, then prints the final status
and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move sequence that results in a horizontal win for Player X.
    
    Returns:
        The final game state after executing all moves.
    """
    # Create a new game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical sequence: Player X places stones horizontally in the first row
    # Move positions: (0,0) through (0,8) 
    moves = [(0, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo
    final_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {final_game.status().value}")