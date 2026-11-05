"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs no I/O except for the final print statement.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4)
    # O places at (7, 5) and (7, 6)
    # X places at (7, 7) and (7, 8) 
    # X wins on (7, 8) due to five in a row horizontally
    moves = [
        (7, 0),  # X
        (7, 5),  # O  
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O (does NOT win)
        (7, 3),  # X  
        (7, 8),  # O (does NOT win)
        (7, 4),  # X (WINNER!) - horizontal line 5 or more stones
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Final state should have X_WON
    return game


if __name__ == "__main__":
    # Run the canonical demonstration
    demo_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_game.status().value}")