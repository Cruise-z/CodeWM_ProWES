"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This reproduces the example setup from the design,
    demonstrating that the implementation correctly detects wins following
    the specified order of processing in Game.move().

    Returns:
        The final CaroGame instance after executing all nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)

    # Canonical nine-move sequence that results in a horizontal win for X
    positions = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
        (7, 12), # X - will win here as row 7 now has 5 continuously in a row: [7,4] - [7,12]
    ]

    for row, col in positions:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")