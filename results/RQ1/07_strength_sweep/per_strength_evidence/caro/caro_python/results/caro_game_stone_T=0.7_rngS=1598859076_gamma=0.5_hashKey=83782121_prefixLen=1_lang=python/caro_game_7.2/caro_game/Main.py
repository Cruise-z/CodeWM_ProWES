"""
Main entry point for the Caro game.
This script performs the canonical nine-move demonstration
that results in a horizontal win for Player X.
"""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    This function performs the exact sequence of moves needed to achieve
    a horizontal win for Player X in the first row of the board.
    
    Returns:
        The CaroGame instance in its final state (Status.X_WON).
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence of nine moves resulting in X win
    # These coordinates represent positions in the first row (row 0)
    canonical_moves = [
        (0, 0),  # X places first stone
        (0, 1),  # O places second stone
        (0, 2),  # X places third stone
        (0, 3),  # O places fourth stone
        (0, 4),  # X places fifth stone
        (0, 5),  # O places sixth stone
        (0, 6),  # X places seventh stone
        (0, 7),  # O places eighth stone
        (0, 8),  # X places ninth stone - creates 5-in-a-row horizontally
    ]
    
    # Apply each move in the sequence
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game

if __name__ == "__main__":
    # Run the demo and capture the result
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")