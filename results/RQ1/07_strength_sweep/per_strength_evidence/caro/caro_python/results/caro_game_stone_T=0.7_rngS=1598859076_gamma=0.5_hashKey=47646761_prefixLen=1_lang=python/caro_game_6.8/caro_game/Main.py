"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence.
    
    This method performs the exact sequence of moves necessary to
    produce a horizontal win for player X in the canonical 15x15 board
    layout. It then prints the final game status and exits.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
        (7, 1),  # X places stone (creates five in a row)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()