"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 0),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default size (15x15) and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve a horizontal win for X
    # These coordinates are chosen to create a horizontal line of 5 X's
    # and then continue to make a total of 9 moves
    
    # First five moves: X places stones horizontally
    moves = [
        (7, 0),  # Row 7, Column 0
        (7, 1),  # Row 7, Column 1
        (7, 2),  # Row 7, Column 2
        (7, 3),  # Row 7, Column 3
        (7, 4),  # Row 7, Column 4
        # Next four moves: O and X continue the pattern
        (6, 0),  # Row 6, Column 0 (O's move)
        (6, 1),  # Row 6, Column 1 (X's move)
        (6, 2),  # Row 6, Column 2 (O's move)
        (6, 3),  # Row 6, Column 3 (X's move)
    ]
    
    # Apply all moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")