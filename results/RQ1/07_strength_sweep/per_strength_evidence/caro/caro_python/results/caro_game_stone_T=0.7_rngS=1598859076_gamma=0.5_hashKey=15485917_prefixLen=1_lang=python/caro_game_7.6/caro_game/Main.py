"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

# Canonical nine-move sequence for a horizontal X win
_CANONICAL_MOVES = [
    (7, 6),  # Player X
    (7, 7),  # Player O
    (7, 5),  # Player X
    (7, 8),  # Player O
    (7, 4),  # Player X
    (7, 9),  # Player O
    (7, 3),  # Player X
    (7, 10), # Player O
    (7, 2),  # Player X - wins
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")