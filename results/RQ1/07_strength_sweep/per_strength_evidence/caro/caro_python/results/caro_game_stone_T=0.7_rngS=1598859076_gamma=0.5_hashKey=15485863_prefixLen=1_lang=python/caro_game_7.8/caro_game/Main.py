"""Entrypoint for the canonical Caro game demo.

This script demonstrates the standard gameplay with exactly nine moves,
resulting in a_horizontal X win. It constructs a CaroGame, executes
the sequence, and prints the final status before exiting.
"""

from typing import Final
from caro import CaroGame, Player, Status


def run_demo() -> tuple[CaroGame, Status]:
    """Execute the canonical nine-move sequence and return terminal game state.

    Returns:
        A tuple of (game_instance, final_status) where game_instance is
        the fully played game and final_status is the outcome (should be X_WON).

    The demo sequence is:
    1. X plays (7, 0) - 0-th move
    2. O plays (7, 1) - 1-st move
    3. X plays (7, 2) - 2-nd move
    4. O plays (7, 3) - 3-rd move
    5. X plays (7, 4) - 4-th move
    6. O plays (7, 5) - 5-th move
    7. X plays (7, 6) - 6-th move
    8. O plays (7, 7) - 7-th move
    9. X plays (7, 8) - 8-th move (winning move)

    This sequence creates a continuous horizontal chain of X's from (7,0) through (7,8) 
    which is 9 stones (>= 5) and triggers victory for X.
    """
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Define canonical moves for a horizontal win scenario
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0),  # move 0: X
        (7, 1),  # move 1: O
        (7, 2),  # move 2: X
        (7, 3),  # move 3: O
        (7, 4),  # move 4: X
        (7, 5),  # move 5: O
        (7, 6),  # move 6: X
        (7, 7),  # move 7: O
        (7, 8),  # move 8: X (winning)
    ]

    for i, (r, c) in enumerate(sequence):
        game.move(r, c)
        # Validate that no win occurs before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Validate that 9th move results in X_WIN
        else:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    return game, game.status()


if __name__ == "__main__":
    game, final_status = run_demo()
    print(f"Status: {final_status.value}")