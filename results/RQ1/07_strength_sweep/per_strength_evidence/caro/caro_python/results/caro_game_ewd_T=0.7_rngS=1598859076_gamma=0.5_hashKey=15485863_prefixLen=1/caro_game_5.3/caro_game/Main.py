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
        The final CaroGame instance after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical moves as a list of (row, col) tuples
    moves: List[tuple[int, int]] = [
        (7, 7),  # X plays at (7, 7) 
        (7, 6),  # O plays at (7, 6)
        (7, 8),  # X plays at (7, 8) 
        (7, 5),  # O plays at (7, 5)
        (7, 9),  # X plays at (7, 9) 
        (7, 4),  # O plays at (7, 4)
        (7, 10), # X plays at (7, 10) 
        (7, 3),  # O plays at (7, 3)
        (7, 11), # X plays at (7, 11) - wins horizontally
    ]

    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")