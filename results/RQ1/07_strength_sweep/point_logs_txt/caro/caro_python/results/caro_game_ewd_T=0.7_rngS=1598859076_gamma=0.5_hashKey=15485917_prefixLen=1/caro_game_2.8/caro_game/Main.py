"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions chosen to create a horizontal line of 5 X's in the first row
    moves = [
        (0, 0),  # X plays at (0, 0)
        (1, 0),  # O plays at (1, 0)
        (0, 1),  # X plays at (0, 1)
        (1, 1),  # O plays at (1, 1)
        (0, 2),  # X plays at (0, 2)
        (1, 2),  # O plays at (1, 2)
        (0, 3),  # X plays at (0, 3)
        (1, 3),  # O plays at (1, 3)
        (0, 4),  # X plays at (0, 4) - This should win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")