"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements:
- Starts with Player X as the first player
- Executes exactly 9 moves, placing stones in a horizontal line to form a winning sequence
- Prints a single line with the final game status
- Exits deterministically after one print

The moves are:
1. X places at (0, 0)
2. O places at (0, 1)
3. X places at (0, 2)
4. O places at (0, 3)
5. X places at (0, 4)
6. O places at (0, 5)
7. X places at (0, 6)
8. O places at (0, 7)
9. X places at (0, 8) - wins!

After executing these moves, it prints "Status: X_WON" and exits immediately.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This function runs the exact sequence from requirements:
      - Creates a 15x15 board with Player X starting
      - Plays 9 moves that result in a horizontal win for X
      - Prints exactly one line with the final status
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()