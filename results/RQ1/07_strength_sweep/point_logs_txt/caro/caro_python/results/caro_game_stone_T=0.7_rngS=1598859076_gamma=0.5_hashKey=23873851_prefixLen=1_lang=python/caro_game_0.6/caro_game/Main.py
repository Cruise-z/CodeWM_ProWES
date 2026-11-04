"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

# Canonical nine-move horizontal win sequence for Player X
CANONICAL_MOVES = [
    (7, 6),  # X
    (7, 7),  # O
    (7, 5),  # X
    (7, 8),  # O
    (7, 4),  # X
    (7, 9),  # O
    (7, 3),  # X
    (7, 10), # O
    (7, 2),  # X - should win here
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