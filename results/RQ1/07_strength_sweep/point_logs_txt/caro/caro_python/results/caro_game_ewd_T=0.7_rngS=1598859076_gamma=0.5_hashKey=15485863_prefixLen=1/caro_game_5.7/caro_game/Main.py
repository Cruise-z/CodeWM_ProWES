"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Construct a game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence leading to an X win
    # These moves create a horizontal line of five X's at the top of the board
    moves: List[tuple[int, int]]] = [
        (0, 0),  # X plays first at (0, 0)
        (1, 0),  # O responds at (1, 0)
        (0, 1),  # X plays at (0, 1)
        (1, 1),  # O responds at (1, 1)
        (0, 2),  # X plays at (0, 2)
        (1, 2),  # O responds at (1, 2)
        (0, 3),  # X plays at (0, 3)
        (1, 3),  # O responds at (1, 3)
        (0, 4),  # X plays at (0, 4) - this should result in X win
    ]
    
    # Play each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status of the game once
    print(f"Status: {final_game.status().value}")