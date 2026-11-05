"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, printing the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows the exact sequence prescribed by the design:
    - Creates a CaroGame with default 15x15 board and Player.X as first player
    - Plays exactly 9 moves in a horizontal line
    - Prints a single line indicating the final game status
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal line: rows 7, columns 0-8
    moves = [(7, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()