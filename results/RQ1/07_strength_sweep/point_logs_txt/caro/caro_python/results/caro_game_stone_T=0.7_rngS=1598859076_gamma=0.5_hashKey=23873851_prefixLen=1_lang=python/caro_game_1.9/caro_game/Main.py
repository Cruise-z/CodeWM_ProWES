"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that results in a horizontal X win,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final CaroGame instance after executing all moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that leads to horizontal X win
    # These coordinates are chosen to create a horizontal line of 5 stones
    # after the 9th move (row 7, col 2 through 6 for X)
    moves = [
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 4),  # X move
        (6, 4),  # O move
        (7, 5),  # X move
        (6, 5),  # O move
        (7, 6),  # X move - completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")