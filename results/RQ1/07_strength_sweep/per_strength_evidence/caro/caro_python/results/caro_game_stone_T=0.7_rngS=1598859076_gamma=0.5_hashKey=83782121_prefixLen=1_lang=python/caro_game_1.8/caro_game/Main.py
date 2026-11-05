"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints a single status line and exits.

    Returns:
        The final CaroGame instance after executing the moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (0, 0) to (0, 4) for Player X (first five moves)
    # Then (0, 5) for Player O 
    # Then (0, 6) to (0, 8) for Player X (last three moves)
    moves = [
        (0, 0), (0, 5), (0, 1), (0, 6), (0, 2), 
        (0, 7), (0, 3), (0, 8), (0, 4)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()