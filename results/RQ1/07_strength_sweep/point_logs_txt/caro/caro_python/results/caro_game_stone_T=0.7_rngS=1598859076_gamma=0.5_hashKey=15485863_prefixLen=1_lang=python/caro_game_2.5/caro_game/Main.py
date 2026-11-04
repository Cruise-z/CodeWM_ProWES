"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves without any loops,
    randomness, or external dependencies beyond the caro package.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves create a horizontal line of 5 X's starting at (7, 0)
    game.move(7, 0)  # X plays at (7, 0)
    game.move(6, 0)  # O plays at (6, 0)
    game.move(7, 1)  # X plays at (7, 1)
    game.move(6, 1)  # O plays at (6, 1)
    game.move(7, 2)  # X plays at (7, 2)
    game.move(6, 2)  # O plays at (6, 2)
    game.move(7, 3)  # X plays at (7, 3)
    game.move(6, 3)  # O plays at (6, 3)
    game.move(7, 4)  # X plays at (7, 4) - This creates a horizontal win for X
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")