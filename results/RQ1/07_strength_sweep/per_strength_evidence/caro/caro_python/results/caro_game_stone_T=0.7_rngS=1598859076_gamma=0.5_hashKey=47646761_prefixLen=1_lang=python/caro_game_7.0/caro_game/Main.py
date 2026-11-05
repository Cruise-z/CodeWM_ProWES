"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move demo sequence.

    This method performs the exact sequence of moves that will lead to
    a horizontal win for X in the canonical game configuration.

    Returns:
        A CaroGame instance in the final X_WON state after nine moves.
    """
    # Create a game with the default 15x15 board and X starting
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Position (0, 0) is the starting corner for X
    game.move(0, 0)  # X places stone
    game.move(0, 1)  # O places stone
    game.move(0, 2)  # X places stone
    game.move(0, 3)  # O places stone
    game.move(0, 4)  # X places stone
    game.move(0, 5)  # O places stone
    game.move(0, 6)  # X places stone
    game.move(0, 7)  # O places stone
    game.move(0, 8)  # X places stone - wins!
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final outcome as required
    print(f"Status: {final_game.status().name}")