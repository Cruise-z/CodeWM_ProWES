"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for Player X, then Player O
    moves = [
        (7, 5), (6, 5),  # X, O
        (7, 6), (6, 6),  # X, O
        (7, 7), (6, 7),  # X, O
        (7, 8), (6, 8),  # X, O
        (7, 9),          # X wins
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()