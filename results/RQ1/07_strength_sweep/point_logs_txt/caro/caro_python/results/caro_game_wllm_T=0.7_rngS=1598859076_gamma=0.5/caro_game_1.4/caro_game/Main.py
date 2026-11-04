"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    This function performs exactly nine moves as specified in the design.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for Player X
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 7),  # O places at (7,7)
        (7, 5),  # X places at (7,5)
        (7, 8),  # O places at (7,8)
        (7, 4),  # X places at (7,4)
        (7, 9),  # O places at (7,9)
        (7, 3),  # X places at (7,3)
        (7, 10), # O places at (7,10)
        (7, 2),  # X places at (7,2) - This should result in a win
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final state of the game
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")