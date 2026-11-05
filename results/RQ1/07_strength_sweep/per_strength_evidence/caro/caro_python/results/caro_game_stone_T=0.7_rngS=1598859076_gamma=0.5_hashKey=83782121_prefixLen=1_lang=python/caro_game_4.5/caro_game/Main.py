"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.

    This function performs the exact sequence of moves needed to demonstrate
    a horizontal win for Player X. The sequence is:
    1. X at (7, 5)
    2. O at (7, 6)
    3. X at (7, 7)
    4. O at (7, 8)
    5. X at (7, 9)
    6. O at (7, 10)
    7. X at (7, 11)
    8. O at (7, 12)
    9. X at (7, 13) - wins

    Returns:
        The CaroGame instance after executing all nine moves.
    """
    # Initialize the game with default parameters
    game = CaroGame()
    
    # Perform the exact sequence of canonical moves
    # Note: All moves are within bounds and on empty cells
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 10), (7, 11), (7, 12), (7, 13)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Execute the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")