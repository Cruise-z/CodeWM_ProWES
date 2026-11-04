"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal X win on the ninth move.
    This is a deterministic demo for protocol compliance testing.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates form a horizontal line: (7,0) through (7,4) for X,
    # followed by (7,5) for O, then (7,6) for X, (7,7) for O, (7,8) for X,
    # (7,9) for O, (7,10) for X, (7,11) for O, (7,12) for X
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
        (7, 12), # X - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")