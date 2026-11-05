"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (0,0) to (0,8) - all X, then (0,9) - O
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Final move by O to complete the sequence
    game.move(0, 9)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")