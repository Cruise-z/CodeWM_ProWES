"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state."""
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for Player X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 6), (8, 6), (5, 6), (4, 6)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")