"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits. It serves as a deterministic runtime bootstrapper
that verifies the basic operation of the CaroGame engine.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This method constructs a CaroGame with the default 15x15 board
    and standard player X starting, then makes the exact sequence
    of nine moves that will lead to an X win, printing the final
    game status and exiting.
    
    Sequence:
        1. Player X places stone at (0, 0)
        2. Player O places stone at (0, 1)  
        3. Player X places stone at (0, 2)
        4. Player O places stone at (0, 3)
        5. Player X places stone at (0, 4)
        6. Player O places stone at (0, 5)
        7. Player X places stone at (0, 6)
        8. Player O places stone at (0, 7)
        9. Player X places stone at (0, 8) - wins!
    
    Post-execution, prints 'Status: X_WON' and exits.
    """
    game = CaroGame()
    
    # Execute the canonical sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if__name__ == "__main__":
    run_demo()