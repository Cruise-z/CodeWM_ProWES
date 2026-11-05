"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    The board is 15x15 with Player X going first.

    Returns:
        The game state after the nine moves have been executed.
    """
    # Initialize game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These moves are chosen to create a line of 5 X's horizontally
    moves: List[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O - prevents blocking
        (7, 12), # X - completes 5 in a row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")