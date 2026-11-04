"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The game state after nine moves, which should result in X winning.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This move completes a horizontal line of 5
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


def main() -> NoReturn:
    """Main entry point that runs the demo and prints the final status."""
    game = run_demo()
    print(f"Status: {game.status().value}")
    exit(0)


if __name__ == "__main__":
    main()