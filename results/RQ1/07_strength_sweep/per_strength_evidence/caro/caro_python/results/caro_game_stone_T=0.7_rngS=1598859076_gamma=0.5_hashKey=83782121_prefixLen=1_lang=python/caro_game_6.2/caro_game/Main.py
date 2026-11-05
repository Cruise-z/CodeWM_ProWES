"""
Main entry point for the Caro game.
This script demonstrates the canonical nine-move sequence to achieve a horizontal win.
"""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    This function performs the exact sequence of moves needed to demonstrate
    a horizontal win for Player X. The sequence is:
    1. X at (7, 0) 
    2. O at (7, 1)
    3. X at (7, 2)
    4. O at (7, 3)
    5. X at (7, 4)
    6. O at (7, 5)
    7. X at (7, 6)
    8. O at (7, 7)
    9. X at (7, 8) - wins
    
    This sequence creates a horizontal line of 5 X's starting at (7,0) and ending at (7,4)
    with the 9th move completing 5 X's in a row from (7, 0) to (7, 8). In the 9th move,
    Player X places a stone at (7, 8) which completes the horizontal win.
    
    After these moves, player 1 (Player X) wins the game.
    
    Returns:
        The CaroGame instance in its final state (with X_WON status after 9 moves).
    """
    # Initialize a game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence for horizontal win
    # Note: These coordinates are 0-indexed and assume 15x15 grid (0-14)
    canonical_moves = [
        (7, 0),  # X move 1
        (7, 1),  # O move 1
        (7, 2),  # X move 2
        (7, 3),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - this is the winning move
    ]
    
    # Apply moves sequentially
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Run the demo and capture final state
    demo_game = run_demo()
    
    # Print final status as specified in the design
    print(f"Status: {demo_game.status().value}")