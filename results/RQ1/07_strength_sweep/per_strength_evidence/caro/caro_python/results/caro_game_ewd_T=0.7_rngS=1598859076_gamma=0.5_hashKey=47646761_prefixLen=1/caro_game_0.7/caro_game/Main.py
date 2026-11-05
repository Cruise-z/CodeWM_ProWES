"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Create game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (0,0) through (0,8) - all in same row, creating horizontal line
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (0, 5), (0, 6), (0, 7), (0, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")