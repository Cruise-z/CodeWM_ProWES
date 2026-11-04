"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal X win
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8)
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        A CaroGame instance in X_WON status after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")