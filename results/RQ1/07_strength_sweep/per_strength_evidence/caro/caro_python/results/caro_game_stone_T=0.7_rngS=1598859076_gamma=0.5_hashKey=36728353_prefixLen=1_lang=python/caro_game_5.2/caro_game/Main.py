"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # These moves form a horizontal winning line for X
    moves = [
        (7, 4),  # X plays at center-left
        (6, 4),  # O plays above X
        (7, 5),  # X plays to the right
        (6, 5),  # O plays above X
        (7, 6),  # X plays to the right again
        (6, 6),  # O plays above X
        (7, 7),  # X plays to the right again
        (6, 7),  # O plays above X
        (7, 8),  # X plays to the right again - WINNING MOVE!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()