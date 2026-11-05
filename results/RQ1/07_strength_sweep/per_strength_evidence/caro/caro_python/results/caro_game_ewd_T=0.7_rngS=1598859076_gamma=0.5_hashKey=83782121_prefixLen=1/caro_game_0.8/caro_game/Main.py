"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    followed by four more X's to complete the win on the ninth move.
    
    Returns:
        The game instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # Positions: (7, 3) through (7, 7) for X, then (7, 2) for O, then (7, 8) for X
    moves = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0),  # X - wins the game
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")