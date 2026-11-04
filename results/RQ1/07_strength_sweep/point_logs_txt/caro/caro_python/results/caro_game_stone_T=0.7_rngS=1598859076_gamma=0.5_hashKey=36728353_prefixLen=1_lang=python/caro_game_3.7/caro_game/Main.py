"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.

    The sequence results in a horizontal win for Player.X.
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal win for X
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4),
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7)  # This move completes the five-in-a-row for X
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")