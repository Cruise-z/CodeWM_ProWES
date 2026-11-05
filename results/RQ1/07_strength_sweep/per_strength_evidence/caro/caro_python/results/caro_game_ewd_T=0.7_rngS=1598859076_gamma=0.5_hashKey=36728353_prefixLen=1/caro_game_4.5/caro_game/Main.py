"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game."""
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence:
    # X places at (7, 0) through (7, 4) - no win
    # O places at (7, 5) through (7, 7) - no win
    # X places at (7, 8) - causes win
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6),
        (7, 2), (7, 7), (7, 3), (7, 4),
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")