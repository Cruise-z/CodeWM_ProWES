"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates form a horizontal line: (6,1) through (6,5) for X
    moves: List[tuple[int, int]] = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
        (6, 5),  # X - wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")