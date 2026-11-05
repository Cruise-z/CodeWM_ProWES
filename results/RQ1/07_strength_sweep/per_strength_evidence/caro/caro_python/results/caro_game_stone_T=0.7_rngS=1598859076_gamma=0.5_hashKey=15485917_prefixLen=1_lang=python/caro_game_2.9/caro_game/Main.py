"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demonstrates the core gameplay mechanics.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # starting from (7, 0) to (7, 4) for Player X, then blocked at (7, 5)
    # followed by Player O moves that don't interfere until (7, 6) where 
    # Player X completes the five-in-a-row
    moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 4),  # Player X - this move should win for X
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