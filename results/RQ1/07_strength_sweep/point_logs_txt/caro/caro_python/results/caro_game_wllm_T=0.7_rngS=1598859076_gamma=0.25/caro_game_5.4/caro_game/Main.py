"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
prints the final game status, and exits.
"""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print final status."""
    # Construct game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Canonical sequence: Player X makes five consecutive horizontal moves
    # Then Player O tries to block but can't prevent a win on X's ninth move
    
    # Move sequence (row, col) for horizontal win:
    # X positions: (7, 4) (7, 5) (7, 6) (7, 7) (7, 8) 
    # O positions: (7, 9) (7, 3) (7, 10) (7, 2) (7, 11)
    # This results in a winning line for X on the ninth move
    
    moves = [
        (7, 4),   # X
        (7, 9),   # O
        (7, 5),   # X
        (7, 3),   # O
        (7, 6),   # X
        (7, 10),  # O
        (7, 7),   # X
        (7, 2),   # O
        (7, 8),   # X - WINS
    ]
    
    # Play the exact sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()