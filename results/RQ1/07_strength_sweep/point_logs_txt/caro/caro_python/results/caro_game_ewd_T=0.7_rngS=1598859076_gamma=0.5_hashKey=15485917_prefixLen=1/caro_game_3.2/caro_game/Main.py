"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X_WON status.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve horizontal X win on ninth move
    # These moves form a horizontal line of 5 stones for player X
    canonical_moves = [
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 5),  # X plays at (7, 5)
        (7, 8),  # O plays at (7, 8)
        (7, 4),  # X plays at (7, 4)
        (7, 9),  # O plays at (7, 9)
        (7, 3),  # X plays at (7, 3)
        (7, 10), # O plays at (7, 10)
        (7, 2),  # X plays at (7, 2) - wins here
    ]
    
    # Execute each move in sequence
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")