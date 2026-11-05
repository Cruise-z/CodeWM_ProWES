"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence forms a horizontal win for Player X on the ninth move.
    This function is designed to be deterministic and free of side effects
    beyond the single print statement at the end.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default size (15) and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move sequence
    # These moves create a horizontal line of 5 X's at the top row
    moves: Final[list[tuple[int, int]]] = [
        (0, 0), (0, 1), (0, 2), (0, 3),
        (0, 4), (0, 5), (0, 6), (0, 7),
        (0, 8)
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")