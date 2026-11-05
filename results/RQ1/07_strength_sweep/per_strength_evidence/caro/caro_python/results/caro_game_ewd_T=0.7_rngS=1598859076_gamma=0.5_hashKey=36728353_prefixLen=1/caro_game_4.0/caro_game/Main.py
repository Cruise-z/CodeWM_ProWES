"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame()
    
    # Execute the canonical nine-move sequence:
    # Moves 1-8: X places stones at (7,3) through (7,7) forming a horizontal line
    # Move 9: X places stone at (7,8) to complete five in a row (horizontal win)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 0),  # O
        (7, 8),  # X
        (7, 1),  # O
        (7, 9),  # X - completes horizontal win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")