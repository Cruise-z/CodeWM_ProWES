"""
Runtime entry point for the Caro (Gomoku) game.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits. It follows strict deterministic behavior with no user
interaction or randomness.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This method performs the exact sequence needed for a horizontal
    win by player X, then returns the final CaroGame instance.
    
    Returns:
        CaroGame: The game instance in its final state
    """
    # Create new game with default 15x15 board, X goes first
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal X win: positions (0, 0) through (0, 4) for X
    moves = [
        (0, 0),  # X places stone
        (1, 0),  # O places stone  
        (0, 1),  # X places stone
        (1, 1),  # O places stone
        (0, 2),  # X places stone
        (1, 2),  # O places stone
        (0, 3),  # X places stone
        (1, 3),  # O places stone
        (0, 4)   # X places stone - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the canonical demo
    final_game = run_demo()
    
    # Print single line status and exit
    print(f"Status: {final_game.status().name}")