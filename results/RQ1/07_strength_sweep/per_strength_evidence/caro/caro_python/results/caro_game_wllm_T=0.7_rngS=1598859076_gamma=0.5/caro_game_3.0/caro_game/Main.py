"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal win
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    Returns:
        CaroGame: The game state after nine moves, expecting X_WON status.
    """
    game = CaroGame(first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")