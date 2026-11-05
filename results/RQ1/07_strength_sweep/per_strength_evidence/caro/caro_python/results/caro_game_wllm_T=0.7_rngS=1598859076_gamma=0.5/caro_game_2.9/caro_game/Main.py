"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal X win
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 4),  # X
    (7, 5),  # O
    (7, 3),  # X
    (7, 6),  # O
    (7, 2),  # X
    (7, 7),  # O
    (7, 1),  # X
    (7, 8),  # O
    (7, 0),  # X - wins
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")