"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for running the canonical Caro game
demo sequence. It constructs a CaroGame with default settings, executes
exactly nine moves that result in a horizontal X win, then prints the final
game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        CaroGame: The game instance in its final state after the demo.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute canonical nine-move sequence
    # Moves 1-8: X places stones in a horizontal line
    for col in range(8):
        game.move(7, col)  # Place X stones in row 7
    
    # Move 9: X wins horizontally
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")