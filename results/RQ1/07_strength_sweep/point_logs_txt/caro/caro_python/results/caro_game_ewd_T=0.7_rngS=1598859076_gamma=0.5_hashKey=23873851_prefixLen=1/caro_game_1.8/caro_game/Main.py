"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing all moves
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These coordinates form a horizontal line for Player X
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 7),  # O places at (7,7)
        (7, 5),  # X places at (7,5)
        (7, 8),  # O places at (7,8)
        (7, 4),  # X places at (7,4)
        (7, 9),  # O places at (7,9)
        (7, 3),  # X places at (7,3)
        (7, 10), # O places at (7,10)
        (7, 2),  # X places at (7,2) - this should result in a win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")