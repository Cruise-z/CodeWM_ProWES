"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.
    
    The sequence is designed to result in a horizontal win by Player X
    on the ninth move. This is a deterministic sequence for testing
    and demonstration purposes.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X:
    # Moves are chosen to build up to a horizontal line of exactly 5 stones
    # for X on the 9th move.
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 7),  # O plays at (7,7)
        (7, 5),  # X plays at (7,5)
        (7, 8),  # O plays at (7,8)
        (7, 4),  # X plays at (7,4)
        (7, 9),  # O plays at (7,9)
        (7, 3),  # X plays at (7,3)
        (7, 10), # O plays at (7,10)
        (7, 2),  # X plays at (7,2) - should win here with horizontal line
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()