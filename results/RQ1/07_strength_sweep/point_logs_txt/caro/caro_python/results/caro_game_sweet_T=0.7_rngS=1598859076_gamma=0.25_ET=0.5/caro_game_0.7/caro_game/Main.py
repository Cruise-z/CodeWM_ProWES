"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal win sequence for X
    # Positions chosen to create a horizontal line of 5 stones
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - completes five in a row horizontally
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    # Print the final status
    print(f"Status: {game.status().value}")

    return game


if __name__ == "__main__":
    run_demo()