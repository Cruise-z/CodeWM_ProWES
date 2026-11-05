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
    # Moves 1-8: Place X stones horizontally
    game.move(7, 6)  # X
    game.move(8, 6)  # O
    game.move(7, 7)  # X
    game.move(8, 7)  # O
    game.move(7, 8)  # X
    game.move(8, 8)  # O
    game.move(7, 9)  # X
    game.move(8, 9)  # O
    
    # Move 9: Place X stone to create a line of 5 and win
    game.move(7, 10)  # X - wins
    
    # Print the final status and exit
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()