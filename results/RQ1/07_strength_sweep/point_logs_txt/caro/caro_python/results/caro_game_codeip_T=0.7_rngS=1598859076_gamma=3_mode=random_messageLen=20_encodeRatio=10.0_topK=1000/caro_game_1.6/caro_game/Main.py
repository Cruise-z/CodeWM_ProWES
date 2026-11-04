"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These moves are chosen to create a line of 5 X's horizontally
    moves = [
        (7, 3),  # X plays at (7,3)
        (6, 3),  # O plays at (6,3)
        (7, 4),  # X plays at (7,4)
        (6, 4),  # O plays at (6,4)
        (7, 5),  # X plays at (7,5)
        (6, 5),  # O plays at (6,5)
        (7, 6),  # X plays at (7,6)
        (6, 6),  # O plays at (6,6)
        (7, 7),  # X plays at (7,7) - completes 5 in a row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()