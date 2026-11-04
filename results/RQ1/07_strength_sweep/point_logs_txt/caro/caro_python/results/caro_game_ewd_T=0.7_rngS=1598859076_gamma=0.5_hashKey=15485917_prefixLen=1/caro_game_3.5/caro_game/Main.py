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
    # These moves form a horizontal line of 5 stones starting at row 7, col 0
    moves = [
        (7, 0),  # X places at (7, 0)
        (8, 0),  # O places at (8, 0) - block
        (7, 1),  # X places at (7, 1)
        (8, 1),  # O places at (8, 1) - block
        (7, 2),  # X places at (7, 2)
        (8, 2),  # O places at (8, 2) - block
        (7, 3),  # X places at (7, 3)
        (8, 3),  # O places at (8, 3) - block
        (7, 4),  # X places at (7, 4) - wins!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")