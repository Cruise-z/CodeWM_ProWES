"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a new CaroGame instance
    with default parameters (15x15 board, Player X starts) and makes exactly
    nine moves in a predetermined pattern that leads to X winning.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default parameters
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a line of 5 X's in the first row
    moves = [
        (0, 0),  # X first move
        (1, 0),  # O second move
        (0, 1),  # X third move
        (1, 1),  # O fourth move
        (0, 2),  # X fifth move
        (1, 2),  # O sixth move
        (0, 3),  # X seventh move
        (1, 3),  # O eighth move
        (0, 4),  # X ninth move - completes five in a row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")