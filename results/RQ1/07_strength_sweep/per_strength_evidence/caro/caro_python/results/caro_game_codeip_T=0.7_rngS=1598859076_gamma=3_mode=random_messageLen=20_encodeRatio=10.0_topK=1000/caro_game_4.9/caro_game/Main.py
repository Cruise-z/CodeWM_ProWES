"""Entry point for the Caro game demo.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X. It prints the final game status once
and then exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final status."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # These coordinates form a horizontal line for X to win on the 9th move
    moves = [
        (7, 7),  # X move 1
        (7, 8),  # O move 1
        (7, 6),  # X move 2
        (7, 9),  # O move 2
        (7, 5),  # X move 3
        (7, 10), # O move 3
        (7, 4),  # X move 4
        (7, 11), # O move 4
        (7, 3),  # X move 5 - this makes a horizontal line of 5 stones
    ]
    
    # Apply all moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()