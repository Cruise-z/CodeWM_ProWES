"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame with default
    parameters (15x15 board, X starting), plays exactly nine moves, and
    returns the game object in its final state.

    Returns:
        A CaroGame instance in its final state after nine moves.
    """
    # Construct game with default parameters
    game = CaroGame()

    # Execute the exact canonical nine-move sequence
    # Horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")