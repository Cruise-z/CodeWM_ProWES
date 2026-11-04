"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence:
    1. X plays at (7, 7) 
    2. O plays at (7, 6)
    3. X plays at (7, 8) 
    4. O plays at (7, 5)
    5. X plays at (7, 9) 
    6. O plays at (7, 4)
    7. X plays at (7, 10) 
    8. O plays at (7, 3)
    9. X plays at (7, 11) - wins horizontally
    
    Returns:
        The game state after nine moves, with X as the winner.
    """
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical move sequence
    moves: List[tuple[int, int]] = [
        (7, 7),  # X wins
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")