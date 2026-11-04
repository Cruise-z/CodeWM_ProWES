"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The terminal CaroGame instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")