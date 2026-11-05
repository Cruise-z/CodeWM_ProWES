"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Move positions: (row, col)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game

if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")