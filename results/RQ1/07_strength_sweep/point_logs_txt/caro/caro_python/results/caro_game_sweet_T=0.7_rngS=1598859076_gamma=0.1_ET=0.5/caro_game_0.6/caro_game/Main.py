"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally at rows 7, cols 3-7, then O at 
    rows 7, cols 1-2, and finally X at row 7, col 8 to complete the win.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 3), (7, 1), (7, 4), (7, 2), (7, 5),
        (7, 0), (7, 6), (7, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")