"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The board is 15x15 with Player X starting first.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and Player X as first player
    game = CaroGame()

    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # for Player X on the 9th move (row 7, cols 2-6)
    moves = [
        (7, 2),  # X move 1
        (7, 0),  # O move 1
        (7, 3),  # X move 2
        (7, 1),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - This should create the win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return final game state for testing verification
    return game


if __name__ == "__main__":
    # Run the demonstration and capture the final game state
    final_game = run_demo()
    
    # Print only the final status as required
    print(f"Status: {final_game.status().value}")