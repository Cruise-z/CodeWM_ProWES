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
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win sequence
    # These moves create a horizontal line of 5 X's starting at row 7, col 0
    moves = [
        (7, 0),  # X first
        (6, 0),  # O second
        (7, 1),  # X third
        (6, 1),  # O fourth
        (7, 2),  # X fifth
        (6, 2),  # O sixth
        (7, 3),  # X seventh
        (6, 3),  # O eighth
        (7, 4),  # X ninth - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")