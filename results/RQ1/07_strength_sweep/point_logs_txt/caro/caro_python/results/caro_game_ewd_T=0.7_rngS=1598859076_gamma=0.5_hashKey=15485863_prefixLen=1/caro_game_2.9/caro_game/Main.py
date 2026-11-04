"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These coordinates create a horizontal line of X's that wins on the 9th move
    moves = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays even further left
        (7, 10), # Move 7: X plays even further right
        (7, 3),  # Move 8: O plays leftmost position
        (7, 11)  # Move 9: X plays one spot right of previous, creating a 5-in-a-row
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")