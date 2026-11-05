"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that results in a horizontal X win,
and prints the final game status before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # Position: (7, 0) through (7, 8) - horizontal line
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")