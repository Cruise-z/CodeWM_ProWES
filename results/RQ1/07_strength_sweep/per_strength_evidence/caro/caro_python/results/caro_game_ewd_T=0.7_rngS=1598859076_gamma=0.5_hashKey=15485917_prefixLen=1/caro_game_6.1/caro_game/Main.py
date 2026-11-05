"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.
    
    Returns:
        The terminal CaroGame instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical nine-move sequence
    # Horizontal win for X on the first row
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (1, 0), (1, 1), (1, 2), (1, 3)]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")