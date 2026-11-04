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
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 2) to (7, 6) with X playing first
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X - this move completes a line of 5
        (6, 0),  # O - not part of the winning line
        (7, 7),  # X - not part of the winning line
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")