"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal line of five X's, then continues with O's,
    resulting in an X win on the ninth move.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()

    # Canonical nine-move sequence for horizontal X win:
    # X, O, X, O, X, O, X, O, X
    # Row 7: positions 5, 6, 7, 8, 9, 10, 11, 12, 13
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - Win for X
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")