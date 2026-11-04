"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that results in a horizontal X win,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final CaroGame instance after executing all moves
    """
    # Create game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # These coordinates are chosen to create a horizontal line of 5 X's
    # on the first row (row 0), with X starting first
    moves = [
        (0, 0),  # X first
        (1, 0),  # O second
        (0, 1),  # X third
        (1, 1),  # O fourth
        (0, 2),  # X fifth
        (1, 2),  # O sixth
        (0, 3),  # X seventh
        (1, 3),  # O eighth
        (0, 4),  # X ninth - creates horizontal line of 5, X wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")