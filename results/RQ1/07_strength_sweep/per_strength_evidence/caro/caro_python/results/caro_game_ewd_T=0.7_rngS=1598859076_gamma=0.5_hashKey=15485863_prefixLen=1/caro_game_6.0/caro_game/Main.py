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
        CaroGame instance in X_WON status after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Exact nine-move sequence to create horizontal win for X
    sequence = [
        (7, 7),  # Move 1: X center
        (7, 6),  # Move 2: O left of center
        (7, 8),  # Move 3: X right of center
        (7, 5),  # Move 4: O further left 
        (7, 9),  # Move 5: X further right
        (7, 4),  # Move 6: O even more left
        (7, 10), # Move 7: X even more right  
        (7, 3),  # Move 8: O even more left
        (7, 11)  # Move 9: X wins horizontally (8 consecutive)
    ]
    
    for row, col in sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")