"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence that leads to an X win
    # These coordinates form a horizontal line starting at (7, 0) for X
    moves: List[tuple[int, int]] = [
        (7, 0),  # X first move
        (8, 0),  # O first move (opponent's turn)
        (7, 1),  # X second move
        (8, 1),  # O second move (opponent's turn)
        (7, 2),  # X third move
        (8, 2),  # O third move (opponent's turn)
        (7, 3),  # X fourth move
        (8, 3),  # O fourth move (opponent's turn)
        (7, 4),  # X fifth move (creates winning line!)
    ]
    
    # Apply each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game once
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()