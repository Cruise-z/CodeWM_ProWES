"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This function performs exactly the moves described
    in the specification, prints the final status once, and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal win for X on the 9th move
    # Positions: (6, 0) to (6, 4) for X, then (6, 5) for O, (6, 6) for X, etc.
    # This forms a line of 5 in a row for X
    moves = [
        (6, 0),  # X
        (6, 5),  # O
        (6, 1),  # X
        (6, 6),  # O
        (6, 2),  # X
        (6, 7),  # O
        (6, 3),  # X
        (6, 8),  # O
        (6, 4)   # X - wins
    ]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()