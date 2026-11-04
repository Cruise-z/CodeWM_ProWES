"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X on the
    ninth move. This function constructs a new CaroGame instance, makes
    exactly nine moves, and returns the game state after the final move.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct a new game with default 15x15 board and Player.X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # Move positions: (row, col)
    moves = [
        (7, 5), (8, 5),   # X, O
        (7, 6), (8, 6),   # X, O
        (7, 7), (8, 7),   # X, O
        (7, 8), (8, 8),   # X, O
        (7, 9),           # X - wins here
    ]
    
    # Execute the moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    return game


def main() -> NoReturn:
    """Run the demo and print the final game status once before exiting."""
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
    exit(0)


if __name__ == "__main__":
    main()