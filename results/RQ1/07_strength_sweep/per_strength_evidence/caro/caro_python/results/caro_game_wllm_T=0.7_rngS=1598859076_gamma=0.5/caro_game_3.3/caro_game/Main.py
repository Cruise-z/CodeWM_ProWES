"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions: (row, col) pairs for horizontal win
    positions = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Make each move in sequence
    for row, col in positions:
        game.move(row, col)
    
    # Return final state for testing
    return game


def main() -> NoReturn:
    """Entry point that runs the demo and prints the final status."""
    # Run the canonical sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")
    
    # Exit gracefully after single print
    exit(0)


if __name__ == "__main__":
    main()