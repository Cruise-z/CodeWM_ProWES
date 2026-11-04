"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to achieve
    a horizontal win for Player X on the ninth move. The game is initialized
    with a 15x15 board and Player X going first.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default settings
    game = CaroGame(size=15, first_player=Player.X)

    # Canonical nine-move sequence for horizontal win
    # These coordinates represent a horizontal line of 5 X's
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1) - completes horizontal line of 5
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demonstration
    final_game = run_demo()
    
    # Print the result once as required
    print(f"Status: {final_game.status().value}")