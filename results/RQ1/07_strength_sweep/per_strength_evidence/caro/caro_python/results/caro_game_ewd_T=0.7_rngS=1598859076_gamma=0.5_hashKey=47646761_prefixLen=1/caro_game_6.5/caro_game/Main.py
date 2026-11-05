"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements:
- Starts with Player X as the first player
- Executes exactly 9 moves
- Prints a single line with the final game status
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence and print result.
    
    This function follows these steps:
    1. Creates a CaroGame instance with the default size (15) and X as the first player
    2. Plays exactly 9 moves following the canonical sequence
    3. Prints a single line showing the final game status
    """
    # Create game instance with default parameters 
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # This specific sequence leads to an X win
    moves = [
        (7, 6),   # X move 
        (7, 5),   # O move 
        (7, 8),   # X move 
        (7, 4),   # O move 
        (7, 9),   # X move 
        (7, 3),   # O move 
        (7, 10),  # X move 
        (7, 2),   # O move 
        (7, 11),  # X move - completes the win
    ]
    
    # Apply the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()