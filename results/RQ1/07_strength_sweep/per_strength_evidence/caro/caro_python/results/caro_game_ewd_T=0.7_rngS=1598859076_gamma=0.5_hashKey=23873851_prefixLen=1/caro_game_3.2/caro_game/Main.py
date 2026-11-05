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
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default settings (15x15 board, Player.X first)
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These coordinates form a horizontal line for Player.X
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10), # O eighth
        (7, 2),  # X ninth - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")