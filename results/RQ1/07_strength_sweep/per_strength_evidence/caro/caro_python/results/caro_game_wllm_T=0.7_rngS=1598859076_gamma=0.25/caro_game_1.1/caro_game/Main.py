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

    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates form a horizontal line of 5 stones for Player X
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X - This should create a horizontal win
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")