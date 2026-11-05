"""
Entry point for running the canonical CaroGame demonstration.

This script executes the exact sequence of nine moves that results in
an.horizontal X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the starting player, then executes precisely the nine
    moves that will lead to an X win on the ninth move. Afterward,
    a single line showing the final Status is printed and the program terminates.
    
    Examples:
        >>> run_demo()
        Status: X_WON
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()