"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence and return the final game state.

    This function:
    1. Constructs a CaroGame with default 15x15 board and X starting
    2. Executes exactly nine moves in a horizontal line for X
    3. Returns the resulting game state (should have X_WON status)

    Returns:
        CaroGame: The terminal game state after nine moves.
    """
    # Construct game with defaults
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win for X
    # These positions are chosen to form a horizontal line:
    # (7, 0) through (7, 8) for a total of 9 moves
    moves = [(7, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")