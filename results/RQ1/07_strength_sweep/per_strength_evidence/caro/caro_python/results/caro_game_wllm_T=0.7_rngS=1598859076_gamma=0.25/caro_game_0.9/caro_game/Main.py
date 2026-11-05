"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal X win
CANONICAL_MOVES = [
    (7, 6),  # X
    (7, 5),  # O
    (7, 7),  # X
    (7, 4),  # O
    (7, 8),  # X
    (7, 3),  # O
    (7, 9),  # X
    (7, 2),  # O
    (7, 10), # X - win
]

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")