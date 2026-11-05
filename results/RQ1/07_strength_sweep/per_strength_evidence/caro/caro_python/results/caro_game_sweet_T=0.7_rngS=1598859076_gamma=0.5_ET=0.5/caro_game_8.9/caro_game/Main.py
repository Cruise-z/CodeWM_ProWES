"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This demonstrates the core gameplay mechanics
    including move validation, win detection, and game state transitions.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # These moves are chosen to create a horizontal line of 5 X stones
    # starting from position (7, 0) going right
    moves = [
        (7, 0),  # X plays at center-left
        (6, 0),  # O plays elsewhere
        (7, 1),  # X plays right of first
        (6, 1),  # O plays elsewhere
        (7, 2),  # X plays right of second
        (6, 2),  # O plays elsewhere
        (7, 3),  # X plays right of third
        (6, 3),  # O plays elsewhere
        (7, 4),  # X plays right of fourth - wins!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game

if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")