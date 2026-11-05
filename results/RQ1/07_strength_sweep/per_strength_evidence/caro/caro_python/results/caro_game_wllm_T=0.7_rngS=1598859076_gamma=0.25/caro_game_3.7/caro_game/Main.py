"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are: (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)

    Returns:
        The game state after executing all moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves: List[tuple[int, int]] = [
        (7, 0), (6, 0),   # X, O
        (7, 1), (6, 1),   # X, O
        (7, 2), (6, 2),   # X, O
        (7, 3), (6, 3),   # X, O
        (7, 4),           # X wins
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")