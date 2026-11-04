"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    The game is deterministic and does not involve any user input or randomness.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence leading to X win
    # Positions are chosen to create a horizontal line of five X's
    moves = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays adjacent to X
        (7, 8),  # Move 3: X plays adjacent to first X
        (7, 5),  # Move 4: O plays adjacent to second X
        (7, 9),  # Move 5: X plays adjacent to third X
        (7, 4),  # Move 6: O plays adjacent to fourth X
        (7, 10), # Move 7: X plays adjacent to fifth X
        (7, 3),  # Move 8: O plays adjacent to sixth X
        (7, 11), # Move 9: X plays adjacent to seventh X - wins!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status exactly once as required
    print(f"Status: {final_game.status().value}")