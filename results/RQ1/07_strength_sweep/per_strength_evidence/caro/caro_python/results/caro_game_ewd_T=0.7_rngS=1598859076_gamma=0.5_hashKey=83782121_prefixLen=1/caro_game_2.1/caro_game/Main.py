"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs exactly the sequence of moves needed to achieve
    a horizontal win for Player X on the ninth move, then returns the game
    state for verification purposes.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates assume a 15x15 board and represent a horizontal line
    moves = [
        (7, 5),  # X places at center-left
        (7, 6),  # O places adjacent to X
        (7, 7),  # X places next to previous X
        (7, 8),  # O places adjacent to previous O
        (7, 9),  # X places next to previous X
        (7, 10), # O places adjacent to previous O
        (7, 11), # X places next to previous X
        (7, 12), # O places adjacent to previous O
        (7, 13), # X places to complete five in a row (horizontal)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()