"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration.
    
    This function performs the exact sequence of moves required to 
    achieve a horizontal win for Player X in the center of the board.
    After these moves, it returns the finalized game state.
    
    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    # Initialize the game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical sequence of nine moves resulting in X win:
    # These coordinates represent a horizontal line of 5 X's centered at (7,7) 
    # with 4 more X's forming a horizontal line extending rightward
    moves = [
        (7, 5),  # X places at (7, 5)
        (6, 5),  # O places at (6, 5)
        (7, 6),  # X places at (7, 6)
        (6, 6),  # O places at (6, 6)
        (7, 7),  # X places at (7, 7) 
        (6, 7),  # O places at (6, 7)
        (7, 8),  # X places at (7, 8)
        (6, 8),  # O places at (6, 8)
        (7, 9),  # X places at (7, 9) -> X wins with 5 in row!
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Return final game state
    return game


if __name__ == "__main__":
    # Execute the demo and capture the result
    final_game = run_demo()
    
    # Print final status as specified 
    print(f"Status: {final_game.status().value}")