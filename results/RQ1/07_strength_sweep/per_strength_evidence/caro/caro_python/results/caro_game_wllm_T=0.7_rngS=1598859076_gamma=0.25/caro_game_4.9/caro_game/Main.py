"""
Entry point for the Caro (Five-in-a-row) game.
This module executes the canonical nine-move demonstration,
performing exactly the required sequence to achieve a horizontal win
for Player X, then prints the final game status and exits.
"""

from typing import List, Tuple

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """
    Executes the canonical nine-move sequence that demonstrates a horizontal win.
    
    The sequence is:
    1. X plays at (7, 3)
    2. O plays at (7, 4) 
    3. X plays at (7, 5)
    4. O plays at (7, 6)
    5. X plays at (7, 7)
    6. O plays at (7, 8)
    7. X plays at (7, 9)
    8. O plays at (7, 10)
    9. X plays at (7, 11) - Creates a horizontal win for X
    
    Returns:
        The final state of the game after all moves have been processed.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Define the canonical sequence of moves
    moves: List[Tuple[int, int]] = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")