"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function performs the exact moves without any branching or input.
    
    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default parameters (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Horizontal line pattern: X-O-X-O-X-O-X-O-X
    moves = [
        (7, 6),  # X: Row 7, Col 6
        (7, 5),  # O: Row 7, Col 5
        (7, 7),  # X: Row 7, Col 7
        (7, 4),  # O: Row 7, Col 4
        (7, 8),  # X: Row 7, Col 8
        (7, 3),  # O: Row 7, Col 3
        (7, 9),  # X: Row 7, Col 9
        (7, 2),  # O: Row 7, Col 2
        (7, 10), # X: Row 7, Col 10 - Should win here
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")
    
    # Exit cleanly after printing
    exit(0)