"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X as the winner.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence leading to horizontal X win
    moves = [
        (7, 0),  # Player X
        (8, 0),  # Player O
        (7, 1),  # Player X
        (8, 1),  # Player O
        (7, 2),  # Player X
        (8, 2),  # Player O
        (7, 3),  # Player X
        (8, 3),  # Player O
        (7, 4),  # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")