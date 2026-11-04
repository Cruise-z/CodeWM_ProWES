"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that results in a horizontal X win,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final CaroGame instance after executing all moves.
    """
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # on the 8th row (index 7) for the X player
    moves = [
        (7, 0),  # X plays at row 7, col 0
        (6, 0),  # O plays at row 6, col 0
        (7, 1),  # X plays at row 7, col 1
        (6, 1),  # O plays at row 6, col 1
        (7, 2),  # X plays at row 7, col 2
        (6, 2),  # O plays at row 6, col 2
        (7, 3),  # X plays at row 7, col 3
        (6, 3),  # O plays at row 6, col 3
        (7, 4),  # X plays at row 7, col 4 - completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")