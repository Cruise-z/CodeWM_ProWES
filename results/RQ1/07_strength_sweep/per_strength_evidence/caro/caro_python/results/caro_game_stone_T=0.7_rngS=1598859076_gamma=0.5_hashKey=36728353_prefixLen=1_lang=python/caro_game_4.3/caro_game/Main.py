"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.

    The sequence is designed to result in a horizontal win for Player.X
    on the ninth move. The board is 15x15 with Player.X going first.

    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move horizontal win sequence
    # These moves form a horizontal line for X: (7,0) through (7,4)
    moves = [
        (7, 0),  # X plays first
        (6, 0),  # O responds
        (7, 1),  # X plays
        (6, 1),  # O responds
        (7, 2),  # X plays
        (6, 2),  # O responds
        (7, 3),  # X plays
        (6, 3),  # O responds
        (7, 4),  # X plays - completes 5 in a row horizontally
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")