"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These coordinates represent a horizontal winning line for X
    moves = [
        (7, 3),  # X plays at (7,3)
        (7, 4),  # O plays at (7,4)
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 7),  # X plays at (7,7)
        (7, 8),  # O plays at (7,8)
        (7, 9),  # X plays at (7,9)
        (7, 10), # O plays at (7,10)
        (7, 11), # X plays at (7,11) - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demonstration and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")