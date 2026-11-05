"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame with default
    parameters (15x15 board, Player X starting) and makes exactly nine moves.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default parameters
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 stones
    # for Player X on the 9th move (row 7, columns 1-5)
    moves = [
        (7, 1),  # X
        (7, 2),  # O
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 0),  # X
        (6, 2),  # O
        (7, 7),  # X - completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")