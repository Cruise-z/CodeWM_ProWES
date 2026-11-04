"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence:
    1. X plays at (7, 7) 
    2. O plays at (7, 8) 
    3. X plays at (7, 6) 
    4. O plays at (7, 9) 
    5. X plays at (7, 5) 
    6. O plays at (7, 10) 
    7. X plays at (7, 4) 
    8. O plays at (7, 11) 
    9. X plays at (7, 3) - wins horizontally
    
    Returns:
        The game object in X_WON status after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # The canonical nine-move sequence
    moves: List[tuple[int, int]] = [
        (7, 7),  # X wins horizontally on the ninth move (7,3)
        (7, 8),  # O
        (7, 6),  # X 
        (7, 9),  # O
        (7, 5),  # X 
        (7, 10), # O
        (7, 4),  # X 
        (7, 11), # O
        (7, 3),  # X - wins
    ]

    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")