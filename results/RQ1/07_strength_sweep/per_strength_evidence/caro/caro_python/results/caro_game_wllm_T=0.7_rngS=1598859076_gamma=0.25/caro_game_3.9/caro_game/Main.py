"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    Moves are:
    1. (7, 6) X
    2. (7, 7) O
    3. (7, 5) X
    4. (7, 8) O
    5. (7, 4) X
    6. (7, 9) O
    7. (7, 3) X
    8. (7, 10) O
    9. (7, 2) X - Creates a horizontal win

    Returns:
        The game state after all moves have been processed.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves: List[tuple] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")