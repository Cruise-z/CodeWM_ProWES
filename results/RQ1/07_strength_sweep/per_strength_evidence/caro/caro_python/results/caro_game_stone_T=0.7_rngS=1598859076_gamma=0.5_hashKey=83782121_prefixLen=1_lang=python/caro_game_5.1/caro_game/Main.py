"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    This function performs the exact sequence of moves needed to
    achieve a horizontal win for Player X in the first row. The
    sequence is as follows:
    1. X at (0, 0)
    2. O at (1, 0)
    3. X at (0, 1)
    4. O at (2, 0)
    5. X at (0, 2)
    6. O at (3, 0)
    7. X at (0, 3)
    8. O at (4, 0)
    9. X at (0, 4) - Win!
    
    Returns:
        The CaroGame instance in its final state (X_WON status)
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Perform the exact sequence of nine moves
    # Note: All moves are within bounds and on empty cells
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(2, 0)  # O
    game.move(0, 2)  # X
    game.move(3, 0)  # O
    game.move(0, 3)  # X
    game.move(4, 0)  # O
    game.move(0, 4)  # X - Wins!
    
    return game


if __name__ == "__main__":
    # Run the demonstration
    demo_game = run_demo()
    
    # Print final status as required
    print(f"Status: {demo_game.status().value}")