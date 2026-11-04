"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) for the first five moves
    # O places at (7, 5) and (7, 6) to block or continue
    # X places at (7, 7) and (7, 8) to complete the line
    
    # Move 1: X at (7, 0)
    game.move(7, 0)
    # Move 2: O at (7, 5) 
    game.move(7, 5)
    # Move 3: X at (7, 1)
    game.move(7, 1)
    # Move 4: O at (7, 6)
    game.move(7, 6)
    # Move 5: X at (7, 2)
    game.move(7, 2)
    # Move 6: O at (7, 7)
    game.move(7, 7)
    # Move 7: X at (7, 3)
    game.move(7, 3)
    # Move 8: O at (7, 8)
    game.move(7, 8)
    # Move 9: X at (7, 4) - completes horizontal line of 5
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    # Execute the demo and capture final state
    final_game = run_demo()
    
    # Print result as required
    print(f"Status: {final_game.status().value}")