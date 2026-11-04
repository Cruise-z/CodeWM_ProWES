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
    After these moves, it prints the final game status and exits.
    
    Returns:
        CaroGame: The game instance with the demonstrated sequence executed.
    """
    # Initialize the game with default settings (15x15 board, Player X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places stones at positions that will eventually form a horizontal line of 5
    # These coordinates are chosen to create a win condition on the 9th move
    moves = [
        (7, 5),  # X - 1st move
        (7, 4),  # O - 2nd move
        (7, 6),  # X - 3rd move
        (7, 3),  # O - 4th move
        (7, 7),  # X - 5th move
        (7, 2),  # O - 6th move
        (7, 8),  # X - 7th move
        (7, 1),  # O - 8th move
        (7, 9),  # X - 9th move (creates horizontal win)
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Print final game state
    print(f"Status: {game.status().value}")
    
    # Return the finished game for testing purposes
    return game


if __name__ == "__main__":
    # Execute the demonstration
    run_demo()