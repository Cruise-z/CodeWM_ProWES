"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 0),
    followed by four more X's at (7, 5), (7, 6), (7, 7), and (7, 8).
    This results in an X win on the ninth move.
    
    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are designed to create a horizontal line of 5 X's at row 7
    moves = [
        (7, 0),  # X place at (7, 0)
        (0, 0),  # O place at (0, 0)
        (7, 1),  # X place at (7, 1)
        (0, 1),  # O place at (0, 1)
        (7, 2),  # X place at (7, 2)
        (0, 2),  # O place at (0, 2)
        (7, 3),  # X place at (7, 3)
        (0, 3),  # O place at (0, 3)
        (7, 4),  # X place at (7, 4) - completes 5 in a row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")