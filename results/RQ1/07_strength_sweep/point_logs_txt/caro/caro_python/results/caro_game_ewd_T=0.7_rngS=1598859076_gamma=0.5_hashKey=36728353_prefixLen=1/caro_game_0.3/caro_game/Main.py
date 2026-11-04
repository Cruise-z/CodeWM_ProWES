"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")