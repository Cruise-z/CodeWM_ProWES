"""
Entry point for the Caro Game demo.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits. It follows strict deterministic behaviour without side-effects
or external dependencies beyond the CaroGame implementation.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the starting player, then executes precisely the nine
    moves that result in a horizontal win for X, printing exactly
    one line with the final outcome 'Status: X_WON' before exiting.
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if "__main__" == __name__":
    run_demo()