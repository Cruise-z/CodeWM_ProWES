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
    # Construct game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Horizontal win pattern for X: rows 7, columns 0-4
    moves = [
        (7, 0),  # X first
        (7, 1),  # O second
        (7, 2),  # X third
        (7, 3),  # O fourth
        (7, 4),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth (winning move)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")