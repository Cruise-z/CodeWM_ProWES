"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for X to place stones horizontally
    moves = [
        (7, 5),  # X places at center row, 5th column
        (7, 6),  # O places adjacent to X
        (7, 4),  # X places left of previous X
        (7, 7),  # O places adjacent to previous O
        (7, 3),  # X places left of previous X
        (7, 8),  # O places adjacent to previous O
        (7, 2),  # X places left of previous X
        (7, 9),  # O places adjacent to previous O
        (7, 1),  # X places left of previous X - this creates a horizontal line of 5
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")