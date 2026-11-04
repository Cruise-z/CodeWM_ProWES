"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. This function performs no input/output beyond
    the final print statement.

    Returns:
        The game state after executing all nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 3) to (7, 7) on a 15x15 board
    moves: List[tuple[int, int]] = [
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (6, 0),  # O - block X's potential, but not enough for O win
        (7, 7),  # X - completes 5-in-a-row horizontal for X
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")