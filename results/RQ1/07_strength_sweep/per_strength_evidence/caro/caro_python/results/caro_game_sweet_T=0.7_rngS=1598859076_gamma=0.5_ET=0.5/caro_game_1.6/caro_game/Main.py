"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    This function performs exactly nine moves as specified in the design.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # Move positions: (row, col) pairs for Player X
    moves = [
        (7, 5),  # First move
        (7, 6),  # Second move
        (7, 7),  # Third move
        (7, 8),  # Fourth move
        (7, 9),  # Fifth move
        (7, 4),  # Sixth move (completing line of 5)
        (6, 5),  # Seventh move by O
        (6, 6),  # Eighth move by O
        (7, 10), # Ninth move by X (winning move)
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")