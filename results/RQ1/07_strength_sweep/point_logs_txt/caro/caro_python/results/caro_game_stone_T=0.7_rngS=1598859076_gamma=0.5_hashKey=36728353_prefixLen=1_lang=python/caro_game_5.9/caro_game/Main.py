"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final result."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence
    # Moves: (0, 0) to (0, 8) to form a horizontal win for X
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
             (1, 0), (1, 1), (1, 2), (0, 5)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()