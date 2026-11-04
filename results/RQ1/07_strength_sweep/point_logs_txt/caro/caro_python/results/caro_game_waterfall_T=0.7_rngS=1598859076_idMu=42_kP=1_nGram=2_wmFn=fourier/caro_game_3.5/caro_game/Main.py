"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status

# Canonical nine-move sequence for a horizontal win by X
_CANONICAL_MOVES: Final[tuple[tuple[int, int], ...]] = (
    (7, 5),  # X first
    (7, 6),  # O second
    (7, 7),  # X third
    (7, 8),  # O fourth
    (7, 9),  # X fifth
    (7, 10),  # O sixth
    (7, 11),  # X seventh
    (7, 12),  # O eighth
    (7, 13),  # X ninth - should win
)


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.

    Returns:
        The CaroGame instance after executing the sequence, which should be in X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")