"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
by player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    # Moves 1-8: Player X places stones horizontally
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        # Player O responds
        (6, 6), (6, 7), (6, 8), (6, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()