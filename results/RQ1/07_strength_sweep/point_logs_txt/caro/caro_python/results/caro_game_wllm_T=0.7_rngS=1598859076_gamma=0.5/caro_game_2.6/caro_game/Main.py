"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player.X on the ninth move.
    Prints the final status once and exits.
    
    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These moves are chosen to create a line of 5 X's in the first row
    moves: List[tuple[int, int]] = [
        (0, 0),  # X plays first
        (1, 0),  # O plays second
        (0, 1),  # X plays third
        (1, 1),  # O plays fourth
        (0, 2),  # X plays fifth
        (1, 2),  # O plays sixth
        (0, 3),  # X plays seventh
        (1, 3),  # O plays eighth
        (0, 4),  # X plays ninth - wins!
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status and exit
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()