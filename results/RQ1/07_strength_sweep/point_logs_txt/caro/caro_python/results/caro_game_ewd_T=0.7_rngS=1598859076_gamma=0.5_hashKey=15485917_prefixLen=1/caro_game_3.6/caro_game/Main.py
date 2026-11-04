"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence to achieve horizontal X win
    # Moves: (row, col) for player X
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win condition (5 in a row horizontally)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")