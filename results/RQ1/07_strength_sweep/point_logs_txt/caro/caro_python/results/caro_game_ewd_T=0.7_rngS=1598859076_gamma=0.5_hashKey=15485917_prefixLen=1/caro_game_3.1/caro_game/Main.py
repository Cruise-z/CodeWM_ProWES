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
    
    # Canonical nine-move horizontal win sequence for player X
    # These moves are hardcoded to ensure deterministic behavior
    moves = [
        (7, 4),  # X plays at (7,4)
        (7, 3),  # O plays at (7,3)  
        (7, 5),  # X plays at (7,5)
        (7, 2),  # O plays at (7,2)
        (7, 6),  # X plays at (7,6)
        (7, 1),  # O plays at (7,1)
        (7, 7),  # X plays at (7,7)
        (7, 0),  # O plays at (7,0)
        (7, 8),  # X plays at (7,8) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")