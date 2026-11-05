"""Entrypoint for the Caro game demonstrating the canonical nine-move sequence."""

from typing import Final
from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    Returns:
        A CaroGame instance in X_WON status after exactly nine moves.
    """
    # Create a new game with default settings
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates create a continuous line of 5 X's horizontally
    moves: Final[list[tuple[int, int]]] = [
        (7, 7), (7, 6), (7, 8), (7, 5),
        (7, 9), (7, 4), (7, 10), (7, 3),
        (7, 11)  # This move completes the line of 5
    ]
    
    # Execute each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single output line
    print(f"Status: {final_game.status().value}")