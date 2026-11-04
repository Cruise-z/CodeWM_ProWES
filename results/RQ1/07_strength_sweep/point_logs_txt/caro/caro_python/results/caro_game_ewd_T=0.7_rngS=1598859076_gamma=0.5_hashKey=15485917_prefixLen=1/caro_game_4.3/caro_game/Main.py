"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The terminal CaroGame instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Placing X at positions (7, 0) through (7, 8) to achieve horizontal win
    canonical_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                       (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")