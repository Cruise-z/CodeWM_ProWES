"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function performs the exact moves without any branching or input.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions chosen to create a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X first move
        (7, 5),  # O second move
        (7, 7),  # X third move
        (7, 4),  # O fourth move
        (7, 8),  # X fifth move
        (7, 3),  # O sixth move
        (7, 9),  # X seventh move
        (7, 2),  # O eighth move
        (7, 10), # X ninth move - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")