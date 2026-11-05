"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")