"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    The board is 15x15 with Player X starting first.

    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These moves form a line of 5 X's horizontally
    moves: List[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - This should result in a win for X
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")