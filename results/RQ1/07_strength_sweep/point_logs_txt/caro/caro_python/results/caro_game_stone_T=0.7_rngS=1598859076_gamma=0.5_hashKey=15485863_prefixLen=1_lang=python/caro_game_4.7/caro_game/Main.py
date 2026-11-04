"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status
from caro.errors import GameOverError


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        The game instance in its final state (X_WON status).
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These moves create a continuous line of 5 X's horizontally
    moves: List[tuple[int, int]] = [
        (7, 0),  # X first move
        (8, 0),  # O first move
        (7, 1),  # X second move
        (8, 1),  # O second move
        (7, 2),  # X third move
        (8, 2),  # O third move
        (7, 3),  # X fourth move
        (8, 3),  # O fourth move
        (7, 4),  # X fifth move (winning move)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        try:
            game.move(row, col)
        except GameOverError:
            # Should not happen in this deterministic sequence
            raise RuntimeError("Game unexpectedly ended")
    
    # Verify that we have a winner
    if game.status() != Status.X_WON:
        raise RuntimeError(f"Expected X_WON but got {game.status()}")
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")