"""
Main entry point for the Caro game.
This script performs the canonical nine-move demonstration:
- X starts and places stones horizontally
- O follows with vertical placement
- X achieves a horizontal win on the 9th move
- Prints status once and exits
"""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    This function performs the exact sequence:
    1. X places at (7, 0) 
    2. O places at (6, 0)
    3. X places at (7, 1)
    4. O places at (6, 1) 
    5. X places at (7, 2)
    6. O places at (6, 2)
    7. X places at (7, 3)
    8. O places at (6, 3)
    9. X places at (7, 4) - wins with 5 in a row horizontal
    
    Returns:
        The CaroGame instance in the state after these moves.
    """
    # Construct game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical sequence for horizontal win
    # X places horizontally: (7, 0), (7, 1), (7, 2), (7, 3), (7, 4)
    # O places vertically: (6, 0), (6, 1), (6, 2), (6, 3) 
    
    # 1. X at (7, 0)
    game.move(7, 0)
    # 2. O at (6, 0) 
    game.move(6, 0)
    # 3. X at (7, 1)
    game.move(7, 1)
    # 4. O at (6, 1)
    game.move(6, 1)
    # 5. X at (7, 2)
    game.move(7, 2)
    # 6. O at (6, 2)
    game.move(6, 2)
    # 7. X at (7, 3)
    game.move(7, 3)
    # 8. O at (6, 3)
    game.move(6, 3)
    # 9. X at (7, 4) - wins
    game.move(7, 4)
    
    return game
    

if __name__ == "__main__":
    # Run canonical sequence and print result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")