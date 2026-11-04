"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    The game starts with Player X as the first player on a 15x15 board.

    Returns:
        CaroGame: The game state after completing the canonical moves.
    """
    # Create a new game with default settings
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates place X tokens horizontally at positions (7,0) through (7,8)
    moves: Final[list[tuple[int, int]]] = [
        (7, 0),  # Move 1: X plays at (7,0)
        (8, 0),  # Move 2: O plays at (8,0) 
        (7, 1),  # Move 3: X plays at (7,1)
        (8, 1),  # Move 4: O plays at (8,1)
        (7, 2),  # Move 5: X plays at (7,2)
        (8, 2),  # Move 6: O plays at (8,2)
        (7, 3),  # Move 7: X plays at (7,3)
        (8, 3),  # Move 8: O plays at (8,3)
        (7, 4),  # Move 9: X plays at (7,4) - this should result in X winning
    ]
    
    # Execute each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final state of the game
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status of the game
    print(f"Status: {final_game.status().value}")