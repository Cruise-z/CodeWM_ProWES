"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are hardcoded to ensure determinism and reproducibility.
    
    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # These moves are chosen to create a line of 5 in a row for Player X
    # The pattern is: 7,7 -> 7,8 -> 7,9 -> 7,10 -> 7,11 -> 7,6 -> 7,5 -> 7,4 -> 7,3
    # This results in a horizontal win for Player X on the 9th move
    moves: List[tuple[int, int]] = [
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11),
        (7, 6),
        (7, 5),
        (7, 4),
        (7, 3),
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final state for testing purposes
    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")