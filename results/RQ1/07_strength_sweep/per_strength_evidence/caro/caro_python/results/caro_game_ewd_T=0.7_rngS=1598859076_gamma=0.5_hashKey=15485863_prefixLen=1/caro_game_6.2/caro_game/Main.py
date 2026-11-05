"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo sequence:
    1. X plays (7,3)
    2. O plays (7,4) 
    3. X plays (7,5)
    4. O plays (7,6)
    5. X plays (7,7)
    6. O plays (7,8)
    7. X plays (7,9)
    8. O plays (7,10)
    9. X plays (7,11) - wins horizontally
    
    Returns:
        CaroGame: The game object in terminal state after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves as a list of (row, col) tuples
    moves: List[tuple[int, int]] = [
        (7, 3),  # X plays (7,3)
        (7, 4),  # O plays (7,4)
        (7, 5),  # X plays (7,5)
        (7, 6),  # O plays (7,6)
        (7, 7),  # X plays (7,7)
        (7, 8),  # O plays (7,8)
        (7, 9),  # X plays (7,9)
        (7, 10), # O plays (7,10)
        (7, 11)  # X plays (7,11) - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")