"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration.
    
    This function performs the exact sequence of moves required to 
    achieve a horizontal win for Player X in the center of a 15x15 board.
    
    Returns:
        CaroGame: The game state after executing all moves.
    """
    # Initialize the game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical sequence of nine moves creating a horizontal win for X:
    # These coordinates represent positions on an empty 15x15 grid
    # The sequence creates a horizontal line of exactly 5 X's starting at (7, 5)
    moves = [
        (7, 5),  # X places first stone (row 7, col 5)
        (7, 4),  # O places second stone (row 7, col 4)
        (7, 6),  # X places third stone (row 7, col 6)
        (7, 3),  # O places fourth stone (row 7, col 3)
        (7, 7),  # X places fifth stone (row 7, col 7)
        (7, 2),  # O places sixth stone (row 7, col 2)
        (7, 8),  # X places seventh stone (row 7, col 8)
        (7, 1),  # O places eighth stone (row 7, col 1)
        (7, 9),  # X places ninth stone (row 7, col 9) - completes 5-in-a-row!
    ]
    
    # Apply each move in the sequence
    for row, col in moves:
        game.move(row, col)
        
    # The game ends after the 9th move with X winning
    # Verify game state
    assert game.status() == Player.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Return the finalized game state
    return game
    

if __name__ == "__main__":
    # Run the demonstration
    demo_game = run_demo()
    
    # Print final status (required by specification) 
    print(f"Status: {demo_game.status().value}")