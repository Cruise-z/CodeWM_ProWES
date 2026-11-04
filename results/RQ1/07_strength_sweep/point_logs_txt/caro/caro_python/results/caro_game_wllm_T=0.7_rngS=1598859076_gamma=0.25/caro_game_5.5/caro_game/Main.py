"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration and return the final game state."""
    # Construct game with default 15x15 board and Player.X going first
    game = CaroGame()
    
    # Execute the exact canonical sequence that leads to X winning horizontally
    # Move positions: (row, col) where rows/columns are 0-indexed
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 8),  # X
        (7, 4),  # O
        (7, 9),  # X
        (7, 3),  # O
        (7, 10), # X
        (7, 2),  # O
        (7, 11), # X - X wins with horizontal 5-in-a-row
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final state
    final_game = run_demo()
    
    # Print the game status as a single line
    print(f"Status: {final_game.status().value}")