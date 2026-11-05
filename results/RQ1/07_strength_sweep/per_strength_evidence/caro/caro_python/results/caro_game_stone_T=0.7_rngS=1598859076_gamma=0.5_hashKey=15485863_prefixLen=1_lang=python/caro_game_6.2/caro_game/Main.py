"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status
from caro.errors import GameOverError


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence is designed to produce a horizontal win for Player X
    on the ninth move. This follows standard Gomoku conventions for a simple
    winning pattern.
    
    Returns:
        A CaroGame instance in the final state after nine moves.
        
    Raises:
        GameOverError: If the game ends prematurely due to an unexpected state.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These positions create a continuous line of 5 X's horizontally
    sequence: List[tuple[int, int]] = [
        (7, 7),  # Move 1: X plays in the center
        (7, 6),  # Move 2: O responds
        (7, 8),  # Move 3: X plays adjacent
        (7, 5),  # Move 4: O responds
        (7, 9),  # Move 5: X plays adjacent
        (7, 4),  # Move 6: O responds
        (7, 10), # Move 7: X plays adjacent
        (7, 3),  # Move 8: O responds
        (7, 11)  # Move 9: X wins horizontally
    ]
    
    # Play each move in the sequence
    for row, col in sequence:
        game.move(row, col)
    
    # The game should be in X_WON status now
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single output line
    print(f"Status: {final_game.status().value}")