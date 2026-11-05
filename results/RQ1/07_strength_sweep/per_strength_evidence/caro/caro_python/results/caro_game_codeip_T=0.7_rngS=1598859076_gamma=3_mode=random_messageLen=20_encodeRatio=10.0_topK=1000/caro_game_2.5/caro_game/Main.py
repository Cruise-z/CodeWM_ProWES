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
    # These coordinates are chosen to create a horizontal line of 5 stones
    # after the 9th move in the top-left region of the board
    moves = [
        (7, 7),  # X move 1
        (7, 8),  # O move 1
        (7, 6),  # X move 2
        (7, 9),  # O move 2
        (7, 5),  # X move 3
        (7, 10), # O move 3
        (7, 4),  # X move 4
        (7, 11), # O move 4
        (7, 3),  # X move 5 - this completes the line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status once
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()