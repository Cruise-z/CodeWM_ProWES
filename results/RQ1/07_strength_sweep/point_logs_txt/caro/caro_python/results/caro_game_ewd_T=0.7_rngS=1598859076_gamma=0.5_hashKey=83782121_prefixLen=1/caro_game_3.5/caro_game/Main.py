"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves and exits without
    any loops, input, or randomness.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) to form a horizontal line,
    # then O blocks at (7, 5)
    # Then X places at (7, 6) to complete the line, winning the game.
    # These coordinates are chosen for clarity and consistency with the 15x15 grid.
    
    # X's first move
    game.move(7, 0)
    # O's response
    game.move(7, 5)
    # X's second move
    game.move(7, 1)
    # O's second response
    game.move(7, 6)
    # X's third move
    game.move(7, 2)
    # O's third response
    game.move(7, 7)
    # X's fourth move
    game.move(7, 3)
    # O's fourth response
    game.move(7, 8)
    # X's fifth (final) move - this should result in a win for X
    game.move(7, 4)
    
    # At this point, X has five in a row horizontally and the game is over.
    # The status should now be X_WON
    
    return game


if __name__ == "__main__":
    # Execute the demo and capture the final game state
    final_game = run_demo()
    
    # Print exactly once, in the format requested: "Status: [StatusEnumValue]"
    print(f"Status: {final_game.status().value}")