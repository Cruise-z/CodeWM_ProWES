"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that results in a horizontal X win,
and prints the final game status before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The CaroGame instance in its terminal state after the demo.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move horizontal win sequence
    # These moves create a horizontal line of 5 X's in the top row
    moves = [
        (0, 0),  # X plays at (0, 0)
        (1, 0),  # O plays at (1, 0)
        (0, 1),  # X plays at (0, 1)
        (1, 1),  # O plays at (1, 1)
        (0, 2),  # X plays at (0, 2)
        (1, 2),  # O plays at (1, 2)
        (0, 3),  # X plays at (0, 3)
        (1, 3),  # O plays at (1, 3)
        (0, 4),  # X plays at (0, 4) - this completes the horizontal line of 5
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")