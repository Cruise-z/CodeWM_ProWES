"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are hardcoded to ensure determinism and reproduceability.

    Returns:
        The final game state after executing all nine moves.
    """
    # Create game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal line for X
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins by completing horizontal line of 5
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