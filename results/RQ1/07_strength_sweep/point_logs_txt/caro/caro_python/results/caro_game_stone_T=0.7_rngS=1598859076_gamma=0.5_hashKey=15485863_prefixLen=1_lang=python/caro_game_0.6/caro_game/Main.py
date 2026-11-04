"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 0),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X plays at (7, 0) through (7, 4) - 5 moves
    # O plays at (7, 5) through (7, 7) - 3 moves  
    # X plays at (7, 8) - 1 move (winning move)
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2), 
        (7, 7), (7, 3), (7, 4), (7, 8)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")