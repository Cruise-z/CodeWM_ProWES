"""Runtime bootstrap for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence and return the final game state.
    
    This function implements a deterministic, headless demo that:
    1. Constructs a CaroGame with default 15x15 board and X as first player
    2. Executes exactly nine moves in a horizontal winning sequence for X
    3. Prints the final game status once
    4. Returns the CaroGame object for potential inspection by tests

    Returns:
        CaroGame: The game instance after completing all demo moves
    """
    # Construct game with defaults
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win sequence for X
    # Moves: (0,0) through (0,8) - all row 0, columns 0 to 8
    moves = [(0, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status exactly once as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()