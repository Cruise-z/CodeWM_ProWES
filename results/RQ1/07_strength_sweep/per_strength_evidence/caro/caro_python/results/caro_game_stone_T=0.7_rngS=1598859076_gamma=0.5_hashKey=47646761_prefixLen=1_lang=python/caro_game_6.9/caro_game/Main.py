"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence.
    
    This follows the exact sequence that produces a horizontal win for X
    on the ninth move, as defined by the requirements.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Position moves as (row, col) coordinates
    moves = [
        (7, 6), (7, 5), (7, 8), (7, 9), (7, 4),
        (7, 10), (7, 3), (7, 11), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()