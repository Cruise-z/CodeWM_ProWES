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
        CaroGame: The game instance in its final state.
    """
    # Create a new CaroGame with default settings (15x15 board, X starts first)
    game = CaroGame()
    
    # Perform the exact nine canonical moves to create a horizontal win for X
    # These coordinates represent a horizontal line of 5 X's starting at (7, 5)
    canonical_moves = [
        (7, 5),  # X places first stone
        (7, 6),  # O places second stone
        (7, 7),  # X places third stone
        (7, 8),  # O places fourth stone
        (7, 9),  # X places fifth stone
        (7, 10), # O places sixth stone
        (7, 11), # X places seventh stone
        (7, 12), # O places eighth stone
        (7, 13), # X places ninth stone (creates 5-in-a-row horizontally)
    ]
    
    # Execute the sequence of moves
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Print a single status line indicating the outcome
    print(f"Status: {game.status().value}")
    
    # Return the final game state for verification purposes
    return game


if __name__ == "__main__":
    # Run the demonstration
    run_demo()