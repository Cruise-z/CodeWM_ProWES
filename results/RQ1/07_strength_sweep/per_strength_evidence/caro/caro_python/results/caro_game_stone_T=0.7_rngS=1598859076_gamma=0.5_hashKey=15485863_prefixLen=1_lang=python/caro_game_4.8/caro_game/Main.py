"""Entry point for the Caro game demo.

This script demonstrates the canonical nine-move sequence that leads to
an X win, printing the final status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final CaroGame instance after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win by X
    # These coordinates assume a 15x15 board with 0-based indexing
    moves = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as specified
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()