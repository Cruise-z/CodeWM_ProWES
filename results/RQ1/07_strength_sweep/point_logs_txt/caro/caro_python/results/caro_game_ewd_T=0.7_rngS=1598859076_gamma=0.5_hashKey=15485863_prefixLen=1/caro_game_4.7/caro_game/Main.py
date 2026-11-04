"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence that leads to an X win
    # These are hardcoded coordinates that form a horizontal line of 5 stones for X
    moves: List[tuple[int, int]] = [
        (7, 7),  # X first move
        (8, 7),  # O first move
        (7, 8),  # X second move  
        (8, 8),  # O second move
        (7, 9),  # X third move
        (8, 9),  # O third move
        (7, 10), # X fourth move
        (8, 10), # O fourth move
        (7, 11)  # X fifth move (winning move) 
    ]
    
    # Apply each move in the sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status of the game as a single line
    print(f"Status: {final_game.status().value}")