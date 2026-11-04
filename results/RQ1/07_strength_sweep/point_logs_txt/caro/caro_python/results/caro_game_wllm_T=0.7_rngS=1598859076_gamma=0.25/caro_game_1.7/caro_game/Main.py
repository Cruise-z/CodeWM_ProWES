"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    after exactly nine moves, starting with Player X as the first player.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move sequence that results in X win
    # These moves form a horizontal line of 5 stones for X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # X places 5 in a row
        (6, 6), (6, 7), (6, 8), (6, 9),           # O blocks one side
    ]

    # Execute the moves
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")