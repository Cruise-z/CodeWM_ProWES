"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print the final status."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move horizontal win sequence
    # These moves are chosen to create a horizontal line of 5 X's on row 7
    # starting from column 0, followed by O's to block and then complete X's
    moves = [
        (7, 0, Player.X),  # First X
        (7, 1, Player.O),  # O blocks
        (7, 2, Player.X),  # Second X
        (7, 3, Player.O),  # O blocks  
        (7, 4, Player.X),  # Third X
        (7, 5, Player.O),  # O blocks
        (7, 6, Player.X),  # Fourth X
        (7, 7, Player.O),  # O blocks
        (7, 8, Player.X),  # Fifth X - wins
    ]
    
    # Execute all moves
    for row, col, player in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()