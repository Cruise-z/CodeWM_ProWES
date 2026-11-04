"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
by player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence:
    # Moves 1-8: X plays horizontally in top row
    # Move 9: X wins by completing 5 in a row
    moves = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
        (0, 3),  # O
        (0, 4),  # X
        (0, 5),  # O
        (0, 6),  # X
        (0, 7),  # O
        (0, 8),  # X - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()