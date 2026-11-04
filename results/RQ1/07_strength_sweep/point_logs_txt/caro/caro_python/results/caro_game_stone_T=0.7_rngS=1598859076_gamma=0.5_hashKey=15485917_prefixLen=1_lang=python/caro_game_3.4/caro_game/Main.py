"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to a horizontal X win
    # Move coordinates are zero-indexed
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")