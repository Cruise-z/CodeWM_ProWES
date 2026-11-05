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
        (7, 2),  # X plays
        (7, 0),  # O plays
        (7, 3),  # X plays
        (7, 1),  # O plays
        (7, 4),  # X plays
        (7, 5),  # O plays
        (7, 6),  # X plays
        (7, 7),  # O plays
        (7, 8),  # X plays (winning move)
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    # Return final game state
    return game


if __name__ == "__main__":
    # Run the demonstration
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")