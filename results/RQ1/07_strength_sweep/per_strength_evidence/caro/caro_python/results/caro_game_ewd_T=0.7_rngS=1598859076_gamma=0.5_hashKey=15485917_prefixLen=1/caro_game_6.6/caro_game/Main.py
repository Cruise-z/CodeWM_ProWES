"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move:
    1. X places at (7, 3) - 0-indexed
    2. O places at (7, 4) - 0-indexed
    3. X places at (7, 5) - 0-indexed
    4. O places at (7, 6) - 0-indexed
    5. X places at (7, 7) - 0-indexed
    6. O places at (7, 8) - 0-indexed
    7. X places at (7, 9) - 0-indexed
    8. O places at (7, 10) - 0-indexed
    9. X places at (7, 11) - 0-indexed

    Returns:
        The finalized game instance after the nine moves have been executed.
    """
    game = CaroGame(size=15, first_player=Player.X)

    # Execute canonical moves resulting in a horizontal X win on the ninth move
    canonical_moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]

    for row, col in canonical_moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")