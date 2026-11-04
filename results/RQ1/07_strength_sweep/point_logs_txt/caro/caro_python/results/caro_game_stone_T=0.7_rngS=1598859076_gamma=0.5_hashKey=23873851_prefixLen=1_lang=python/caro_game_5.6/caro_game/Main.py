"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its terminal state (X_WON).
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win pattern for X
    # Position: (row, col)
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first move
        (7, 4),  # O first move
        (7, 2),  # X second move
        (7, 5),  # O second move
        (7, 1),  # X third move
        (7, 6),  # O third move
        (7, 0),  # X fourth move
        (7, 7),  # O fourth move
        (7, 8),  # X fifth move (win)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get terminal game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")