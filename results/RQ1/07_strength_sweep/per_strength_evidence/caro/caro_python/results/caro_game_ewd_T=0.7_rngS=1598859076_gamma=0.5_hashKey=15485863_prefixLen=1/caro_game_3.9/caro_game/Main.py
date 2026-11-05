"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates form a horizontal line starting at (7, 0) going right
    moves: List[tuple[int, int]] = [
        (7, 0),  # X plays here
        (6, 0),  # O plays here
        (7, 1),  # X plays here
        (6, 1),  # O plays here
        (7, 2),  # X plays here
        (6, 2),  # O plays here
        (7, 3),  # X plays here
        (6, 3),  # O plays here
        (7, 4),  # X plays here - this should result in X winning
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()