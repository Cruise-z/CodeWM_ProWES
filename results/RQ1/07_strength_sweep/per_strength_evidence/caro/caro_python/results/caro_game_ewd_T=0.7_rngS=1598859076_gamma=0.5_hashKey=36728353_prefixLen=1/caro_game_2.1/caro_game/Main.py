"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

# Canonical nine-move sequence for a horizontal X win
CANONICAL_MOVES = [
    (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")