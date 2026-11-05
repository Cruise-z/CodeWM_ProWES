"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters, executes exactly nine
canonical moves, and then prints the final game status before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.

    This function performs the exact sequence of moves required to
    demonstrate a horizontal winning condition for player X on the
    15x15 board. It returns the final game state for verification.

    Returns:
        The CaroGame instance in its final state (should show X_WON).
    """
    game = CaroGame()
    
    # Execute canonical nine-move sequence
    # Move 1: X places at (7, 6)
    game.move(7, 6)
    # Move 2: O places at (7, 7)
    game.move(7, 7)
    # Move 3: X places at (7, 8)
    game.move(7, 8)
    # Move 4: O places at (7, 9)
    game.move(7, 9)
    # Move 5: X places at (7, 10)
    game.move(7, 10)
    # Move 6: O places at (7, 5)
    game.move(7, 5)
    # Move 7: X places at (7, 4)
    game.move(7, 4)
    # Move 8: O places at (7, 3)
    game.move(7, 3)
    # Move 9: X places at (7, 2) - This should win
    game.move(7, 2)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")