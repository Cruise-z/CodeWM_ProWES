"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.

    Returns:
        The finalized game instance with X as the winner.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Horizontal win for X on the ninth move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")