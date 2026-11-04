"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X winning horizontally
    moves = [
        (7, 4),  # X plays at (7, 4)
        (7, 3),  # O plays at (7, 3)
        (7, 5),  # X plays at (7, 5)
        (7, 2),  # O plays at (7, 2)
        (7, 6),  # X plays at (7, 6)
        (7, 1),  # O plays at (7, 1)
        (7, 7),  # X plays at (7, 7)
        (7, 0),  # O plays at (7, 0)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")