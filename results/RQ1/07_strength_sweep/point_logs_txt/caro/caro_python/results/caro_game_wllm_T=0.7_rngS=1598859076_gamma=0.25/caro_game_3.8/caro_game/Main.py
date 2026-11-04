"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are hardcoded to ensure determinism and reproduceability.

    Returns:
        The final state of the game after nine moves.
    """
    # Initialize game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # Move positions: (row, col)
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Should result in a win for X
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


def main() -> NoReturn:
    """Entry point for the Caro game runtime.
    
    Constructs a CaroGame, runs the canonical nine-move sequence,
    prints the final game status, and exits.
    """
    # Run the demo sequence
    final_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {final_game.status().value}")
    
    # Exit cleanly
    exit(0)


if __name__ == "__main__":
    main()