"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # Moves are chosen to create a horizontal line of 5 stones for X
    moves = [
        (7, 3),  # X places at (7,3)
        (7, 4),  # O places at (7,4) 
        (7, 2),  # X places at (7,2)
        (7, 5),  # O places at (7,5)
        (7, 1),  # X places at (7,1)
        (7, 6),  # O places at (7,6)
        (7, 0),  # X places at (7,0)
        (7, 7),  # O places at (7,7)
        (7, 8),  # X places at (7,8) - wins!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")