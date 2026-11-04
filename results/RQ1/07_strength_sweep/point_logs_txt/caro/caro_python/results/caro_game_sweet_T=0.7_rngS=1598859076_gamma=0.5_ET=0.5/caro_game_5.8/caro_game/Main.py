"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally in the first row.
    X wins on the 9th move.
    
    Returns:
        The game state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Place X pieces horizontally in the first row (rows 0, cols 0-8)
    for col in range(9):
        game.move(0, col)
    
    # Return the terminal game state
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")