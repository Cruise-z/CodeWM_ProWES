"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame with default
    parameters (15x15 board, X starting), plays exactly nine moves, and
    returns the game object in its final state.

    Returns:
        A CaroGame instance in its final state after nine moves.
    """
    # Construct game with default parameters (15x15 board, X starts)
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")