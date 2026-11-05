"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demonstration sequence."""
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for Player X
    # These coordinates form a horizontal line of 5 stones starting at (7,3)
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - Win on 9th move
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()