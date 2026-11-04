"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player.X on the ninth move.
    This function performs exactly the specified moves without any input,
    randomness, or external dependencies beyond the caro package.
    
    Returns:
        A CaroGame instance in the final state after nine moves, 
        which should have status X_WON.
    """
    # Create a new game with the default 15x15 board and X as first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence
    # These moves create a horizontal line of five X's starting at (7, 0)
    moves = [
        (7, 0),  # X plays first
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - this completes a horizontal win for X
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")