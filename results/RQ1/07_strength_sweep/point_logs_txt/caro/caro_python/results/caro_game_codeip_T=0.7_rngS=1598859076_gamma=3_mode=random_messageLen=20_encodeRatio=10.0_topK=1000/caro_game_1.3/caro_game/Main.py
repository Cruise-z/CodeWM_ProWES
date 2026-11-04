"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # Moves are: (row, col) for X to win horizontally
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins!
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
        
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status once
    print(f"Status: {final_game.status().value}")