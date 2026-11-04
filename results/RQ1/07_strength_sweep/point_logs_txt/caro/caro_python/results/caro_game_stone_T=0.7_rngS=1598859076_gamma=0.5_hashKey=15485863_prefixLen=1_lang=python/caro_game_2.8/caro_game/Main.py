"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence results in a horizontal win for Player X on the ninth move.
    The game is deterministic and follows strict validation precedence.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct a new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)

    # Execute the exact canonical nine-move sequence
    # These moves create a horizontal line of 5 X's starting at row 7, col 0
    moves: Final[list[tuple[int, int]]] = [
        (7, 0),  # X plays first
        (8, 0),  # O plays second
        (7, 1),  # X plays third
        (8, 1),  # O plays fourth
        (7, 2),  # X plays fifth
        (8, 2),  # O plays sixth
        (7, 3),  # X plays seventh
        (8, 3),  # O plays eighth
        (7, 4),  # X plays ninth - wins!
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")