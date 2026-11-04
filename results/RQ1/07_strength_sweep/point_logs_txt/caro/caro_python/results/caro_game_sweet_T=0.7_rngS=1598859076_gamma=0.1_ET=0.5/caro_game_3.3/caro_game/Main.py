"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs no input/output beyond
    the single print statement at the end.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # Positions chosen to create a horizontal line of 5 stones
    # starting from (7, 3) to (7, 7) for Player X
    moves = [
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (6, 0),  # O
        (7, 7),  # X - this completes the horizontal line of 5
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")