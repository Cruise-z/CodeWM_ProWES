"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function performs exactly nine moves: 
    - X places at (7, 0) through (7, 4) 
    - O places at (7, 5) through (7, 6)
    - X places at (7, 7) through (7, 8)
    
    Returns:
        The game state after all nine moves have been executed.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), 
        (7, 2), (7, 3), (7, 4), (7, 7), 
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")