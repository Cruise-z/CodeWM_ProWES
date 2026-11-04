"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The canonical sequence is designed to produce a horizontal win for Player X
    on the ninth move. This sequence ensures all moves are valid and follows
    the expected game flow.

    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates ensure a horizontal five-in-a-row for X on the 9th move
    sequence: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11)  # Move 9: X - wins horizontally
    ]
    
    # Execute each move in the sequence
    for row, col in sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")