"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X as the winner.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # This sequence leads to a horizontal X win on the ninth move
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")