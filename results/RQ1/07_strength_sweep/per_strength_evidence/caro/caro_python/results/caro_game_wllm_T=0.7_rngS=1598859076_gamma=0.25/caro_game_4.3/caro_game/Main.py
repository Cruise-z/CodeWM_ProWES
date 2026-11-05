"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The game state after nine moves, which should result in X winning.
    """
    # Construct game with default size and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions: (row, col) for horizontal win of X
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


def main() -> NoReturn:
    """Run the demo and print the final game status."""
    game = run_demo()
    print(f"Status: {game.status().value}")
    exit(0)


if __name__ == "__main__":
    main()