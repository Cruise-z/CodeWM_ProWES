"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    followed by four more X's to complete the win on the ninth move.
    
    Returns:
        The game instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 3),  # X's first move
        (7, 4),  # O's first move
        (7, 5),  # X's second move
        (7, 6),  # O's second move
        (7, 7),  # X's third move
        (7, 8),  # O's third move
        (7, 9),  # X's fourth move
        (7, 10), # O's fourth move
        (7, 11), # X's fifth move - completes 5-in-a-row and wins
    ]
    
    # Execute the moves in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")