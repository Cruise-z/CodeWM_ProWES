"""Runtime bootstrap for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence and return the final game state.

    This function:
    1. Constructs a CaroGame with default 15x15 board and X as first player
    2. Executes exactly nine moves in a horizontal line (row 7, cols 0-8)
    3. Ensures X wins on the ninth move
    4. Returns the resulting game object for inspection

    Returns:
        CaroGame: The game instance in its final state (X_WON)
    """
    # Create the game with default settings
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win sequence
    # All moves are in row 7, columns 0 through 8
    for col in range(9):
        game.move(7, col)
    
    # Verify the outcome
    assert game.status() == game.status().X_WON
    assert game.winner() == Player.X
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")