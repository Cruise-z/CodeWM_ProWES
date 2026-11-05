"""Entrypoint for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status.
"""
from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final result."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the fixed nine-move sequence:
    # Moves are hardcoded for deterministic, reproducible output
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4),
        (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status as required
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()