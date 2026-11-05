"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print the final status."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()