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
    # These coordinates place X stones horizontally at row 7, columns 0 through 8
    moves: List[tuple[int, int]] = [
        (7, 0),  # X plays first
        (7, 1),  # O plays second
        (7, 2),  # X plays third
        (7, 3),  # O plays fourth
        (7, 4),  # X plays fifth
        (7, 5),  # O plays sixth
        (7, 6),  # X plays seventh
        (7, 7),  # O plays eighth
        (7, 8),  # X plays ninth - wins!
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status once
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()