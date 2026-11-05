"""Entry point for the Caro game demo.

This script demonstrates the canonical nine-move sequence that results in
an X win on a 15x15 board, printing the final status and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final CaroGame instance after completing the demo.
    """
    # Create a new game with default size 15 and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates result in X winning on the 9th move
    moves = [
        (7, 0),  # X plays in the middle row, leftmost column
        (6, 0),  # O plays in the row above
        (7, 1),  # X plays adjacent to first
        (6, 1),  # O plays in the row above
        (7, 2),  # X plays adjacent to second
        (6, 2),  # O plays in the row above
        (7, 3),  # X plays adjacent to third
        (6, 3),  # O plays in the row above
        (7, 4),  # X plays adjacent to fourth - this should result in a win
    ]
    
    # Apply each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as expected by the protocol
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()