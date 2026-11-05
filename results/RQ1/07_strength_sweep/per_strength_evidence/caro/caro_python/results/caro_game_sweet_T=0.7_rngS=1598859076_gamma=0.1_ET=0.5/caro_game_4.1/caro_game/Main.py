"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame instance with
    default parameters (15x15 board, Player X starting) and makes exactly
    nine moves, printing the final game status once before returning.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default size (15) and first player (X)
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from position (7, 0) to (7, 4) and then continuing to (7, 5) to (7, 8)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - completes 5 in a row horizontally
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()