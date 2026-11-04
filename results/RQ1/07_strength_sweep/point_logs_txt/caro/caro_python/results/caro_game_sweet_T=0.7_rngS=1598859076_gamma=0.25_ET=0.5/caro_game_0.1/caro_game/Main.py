"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game is played on a 15x15 board starting with 
    Player X as the first player.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # Positions: (row, col) for each move
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - should win here
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")