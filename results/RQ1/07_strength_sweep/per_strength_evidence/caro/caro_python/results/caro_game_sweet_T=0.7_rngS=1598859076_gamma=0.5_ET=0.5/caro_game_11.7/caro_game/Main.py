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
    # Construct game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X victory
    # Positions are chosen to create a horizontal line of 5+ stones
    moves = [
        (7, 6),  # X
        (7, 5),  # O   
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and obtain final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")