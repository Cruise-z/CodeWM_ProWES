"""Entry point for the Caro game demo.

This script demonstrates the canonical nine-move sequence that leads to
an X win, printing the final status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates are chosen to create a horizontal win for X on the ninth move
    moves = [
        (7, 0),  # Move 1: X plays at (7, 0)
        (8, 0),  # Move 2: O plays at (8, 0)
        (7, 1),  # Move 3: X plays at (7, 1)
        (8, 1),  # Move 4: O plays at (8, 1)
        (7, 2),  # Move 5: X plays at (7, 2)
        (8, 2),  # Move 6: O plays at (8, 2)
        (7, 3),  # Move 7: X plays at (7, 3)
        (8, 3),  # Move 8: O plays at (8, 3)
        (7, 4),  # Move 9: X plays at (7, 4) - this should result in X win
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()