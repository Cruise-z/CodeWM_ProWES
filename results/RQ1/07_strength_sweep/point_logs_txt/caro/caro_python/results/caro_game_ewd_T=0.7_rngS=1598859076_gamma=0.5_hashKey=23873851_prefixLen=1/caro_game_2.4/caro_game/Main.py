"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact nine-move
canonical sequence that results in a horizontal X win, then prints the final
game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final CaroGame instance after executing all moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move horizontal win sequence
    # These moves create a horizontal line of 5 X's starting at row 7, col 0
    moves = [
        (7, 0),  # X first
        (7, 1),  # O second
        (7, 2),  # X third
        (7, 3),  # O fourth
        (7, 4),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")