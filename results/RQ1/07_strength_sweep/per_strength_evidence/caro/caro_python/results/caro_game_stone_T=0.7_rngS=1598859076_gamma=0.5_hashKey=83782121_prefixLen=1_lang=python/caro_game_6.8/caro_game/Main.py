"""
Main entry point for the Caro game.
This script implements the canonical nine-move demonstration
that results in a horizontal win for Player X.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    This function performs the exact sequence of moves required to achieve
    a horizontal win for Player X in the first row of the board.
    
    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical sequence for horizontal win on row 0:
    # X places at (0, 0), (0, 1), (0, 2), (0, 3), (0, 4)
    # Then O places at (0, 5)
    # Then X places at (0, 6), (0, 7), (0, 8), (0, 9)
    # X wins on 9th move at (0, 9)
    moves = [
        (0, 0),  # X
        (0, 5),  # O
        (0, 1),  # X
        (0, 6),  # O
        (0, 2),  # X
        (0, 7),  # O
        (0, 3),  # X
        (0, 8),  # O
        (0, 4),  # X - completes 5 in row, win for X
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demonstration
    demo_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_game.status().value}")