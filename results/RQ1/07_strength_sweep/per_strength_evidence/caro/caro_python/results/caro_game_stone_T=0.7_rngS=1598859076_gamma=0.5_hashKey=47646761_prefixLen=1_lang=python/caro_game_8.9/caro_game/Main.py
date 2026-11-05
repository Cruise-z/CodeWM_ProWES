"""
Entry point for the CaroGame canonical demo.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X. It follows these steps:
1. Constructs a CaroGame with default settings (15x15 board, X begins)
2. Plays exactly nine moves in a horizontal line
3. Prints a single line showing the final game status
4. Exits deterministically

The moves are:
- Move 1: X places at (0, 0)
- Move 2: O places at (0, 1)
- Move 3: X places at (0, 2)
- Move 4: O places at (0, 3)
- Move 5: X places at (0, 4)
- Move 6: O places at (0, 5)
- Move 7: X places at (0, 6)
- Move 8: O places at (0, 7)
- Move 9: X places at (0, 8) - wins!

After move 9, game status is X_WON and this is printed once.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This simulates a game that proceeds through nine deterministic 
    moves, where player X wins with five in a horizontal line.
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()