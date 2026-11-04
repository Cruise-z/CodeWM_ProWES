"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo performs nine moves in a row, with X making the first five moves
    and O making the last four moves. This sequence results in X winning
    horizontally on the ninth move.
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence leading to horizontal X win
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (6, 0),  # X, O
        (7, 1), (6, 1),  # X, O
        (7, 2), (6, 2),  # X, O
        (7, 3), (6, 3),  # X, O
        (7, 4),          # X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")