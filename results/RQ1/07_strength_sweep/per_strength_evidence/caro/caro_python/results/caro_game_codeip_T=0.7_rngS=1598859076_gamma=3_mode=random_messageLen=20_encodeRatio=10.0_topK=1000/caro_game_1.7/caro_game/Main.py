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
    
    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for Player X to win on the 9th move
    moves = [
        (7, 5),  # X plays at row 7, column 5
        (6, 5),  # O plays at row 6, column 5
        (7, 6),  # X plays at row 7, column 6
        (6, 6),  # O plays at row 6, column 6
        (7, 7),  # X plays at row 7, column 7
        (6, 7),  # O plays at row 6, column 7
        (7, 8),  # X plays at row 7, column 8
        (6, 8),  # O plays at row 6, column 8
        (7, 9),  # X plays at row 7, column 9 - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()