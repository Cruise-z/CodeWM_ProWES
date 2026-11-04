"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 0),
    followed by four more X's at (7, 5), (7, 6), (7, 7), (7, 8),
    resulting in an X win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win:
    # Row 7: X at cols 0,1,2,3,4 (creates 5 in a row), then O at 5,6,7,8
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins the game
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the canonical demo and print result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")