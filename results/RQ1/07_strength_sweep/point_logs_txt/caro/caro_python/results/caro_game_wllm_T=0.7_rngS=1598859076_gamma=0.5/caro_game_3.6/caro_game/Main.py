"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are: (7,4), (6,4), (7,5), (6,5), (7,6), (6,6), (7,7), (6,7), (7,8)

    Returns:
        The game state after executing all nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for X at row 7, columns 4-8
    moves: List[tuple] = [
        (7, 4), (6, 4),  # X, O
        (7, 5), (6, 5),  # X, O
        (7, 6), (6, 6),  # X, O
        (7, 7), (6, 7),  # X, O
        (7, 8)           # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")