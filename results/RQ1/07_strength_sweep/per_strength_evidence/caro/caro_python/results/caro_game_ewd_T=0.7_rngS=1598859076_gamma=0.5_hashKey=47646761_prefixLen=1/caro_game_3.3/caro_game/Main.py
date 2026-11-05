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
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - completes five in a row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")