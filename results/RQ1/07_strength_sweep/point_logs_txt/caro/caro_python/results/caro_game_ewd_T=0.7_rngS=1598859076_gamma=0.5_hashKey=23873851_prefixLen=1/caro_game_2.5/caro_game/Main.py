"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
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
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves: (row, col)
    moves = [
        (7, 2),  # X first
        (7, 3),  # O second
        (7, 1),  # X third
        (7, 4),  # O fourth
        (7, 0),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - completes five in a row horizontally
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")