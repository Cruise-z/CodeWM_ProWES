"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally at positions (7,0) through (7,8).
    X wins on the ninth move at (7,8).
    
    Returns:
        The game state after the nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for X to win
    canonical_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")