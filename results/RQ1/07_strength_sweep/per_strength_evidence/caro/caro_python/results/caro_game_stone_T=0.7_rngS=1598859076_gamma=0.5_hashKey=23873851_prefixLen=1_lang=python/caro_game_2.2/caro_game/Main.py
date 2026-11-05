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
        The final CaroGame instance after executing all moves
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # These coordinates form a horizontal line for X to win on the 9th move
    moves = [
        (7, 3),  # X first
        (6, 3),  # O second
        (7, 4),  # X third
        (6, 4),  # O fourth
        (7, 5),  # X fifth
        (6, 5),  # O sixth
        (7, 6),  # X seventh
        (6, 6),  # O eighth
        (7, 7),  # X ninth - creates horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final game status as requested
    print(f"Status: {final_game.status().value}")