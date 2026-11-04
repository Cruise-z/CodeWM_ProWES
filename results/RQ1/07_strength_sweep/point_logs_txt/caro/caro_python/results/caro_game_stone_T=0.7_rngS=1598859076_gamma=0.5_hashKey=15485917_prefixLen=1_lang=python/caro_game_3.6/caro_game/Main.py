"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board is 15x15 with Player.X starting first.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)

    # Canonical nine-move horizontal win sequence for Player X
    # Positions chosen to create a horizontal line of 5 stones
    moves = [
        (7, 4), (8, 4), (7, 5), (8, 5),
        (7, 6), (8, 6), (7, 7), (8, 7),
        (7, 8)  # This move completes the horizontal line for X
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")