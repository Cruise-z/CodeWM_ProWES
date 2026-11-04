"""Entry point for the Caro game demo.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.

    The sequence places X at (7, 0) through (7, 8), creating a horizontal line
    of 9 X stones, which triggers a win condition on the 9th move.
    After the win, the game status should be X_WON.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the canonical nine-move sequence
    # All moves are horizontal, row 7, columns 0 through 8
    for col in range(9):
        game.move(7, col)

    # Return final game state (should be X_WON)
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    # Print the final status line
    print(f"Status: {final_game.status().value}")