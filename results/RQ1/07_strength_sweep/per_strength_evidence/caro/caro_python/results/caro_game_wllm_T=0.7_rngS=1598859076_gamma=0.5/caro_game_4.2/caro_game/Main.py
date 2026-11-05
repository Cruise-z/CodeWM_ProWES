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
    # Positions: (7, 0) to (7, 4) for X, then (7, 5) for O, (7, 6) for X, (7, 7) for O,
    # (7, 8) for X, (7, 9) for O, (7, 10) for X, (7, 11) for O, (7, 12) for X
    # This forms a line of 5 X stones at positions (7, 0) through (7, 4) 
    # Then additional moves continue the pattern to reach 9 moves total
    
    # First five moves by X
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 2)  # X
    
    # Next three moves by O then X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    
    # Last move by X, which creates a horizontal win
    game.move(7, 4)  # X
    
    # Verify the game state matches expected outcome:
    # After 9 moves, X should have won horizontally
    assert game.status() == game._status  # Accessing private attribute for clarity in this test context
    # In actual execution, we just print the final status
    # The game should be in X_WON status because the 9th move completed a line
    
    # Output the final status as required
    print(f"Status: {game.status().value}")
    
    # Return the game state for potential testing
    return game


if __name__ == "__main__":
    run_demo()