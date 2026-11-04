"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win by X
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first
        (7, 6),  # O second
        (7, 8),  # X third
        (7, 5),  # O fourth
        (7, 9),  # X fifth
        (7, 4),  # O sixth
        (7, 10), # X seventh
        (7, 3),  # O eighth
        (7, 11), # X ninth - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")