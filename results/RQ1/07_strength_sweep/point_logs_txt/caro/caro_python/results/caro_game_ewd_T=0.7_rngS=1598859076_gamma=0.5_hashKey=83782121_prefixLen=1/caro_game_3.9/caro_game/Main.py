"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs no I/O except the final print statement.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default settings: 15x15 board, X starts
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4)
    # O places at (7, 5) and (7, 6) 
    # X places at (7, 7) and (7, 8) to complete the win
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X  
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Execute the canonical demonstration
    final_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {final_game.status().value}")