"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    This function performs the exact sequence of moves needed to
    achieve a horizontal win for Player X in the first row. The
    sequence is hardcoded and deterministic.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # Moves are: (row, col) positions for Player X to win
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (2, 0), (3, 0), (0, 5)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demonstration and print the final status
    demo_game = run_demo()
    print(f"Status: {demo_game.status().value}")