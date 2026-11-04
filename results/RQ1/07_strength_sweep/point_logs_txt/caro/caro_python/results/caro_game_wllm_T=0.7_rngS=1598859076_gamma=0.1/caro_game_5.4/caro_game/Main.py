"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence that results in a horizontal X win."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to horizontal X win
    # Move positions: (row, col) forming a horizontal line
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - This move completes a line of 5 X's horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()