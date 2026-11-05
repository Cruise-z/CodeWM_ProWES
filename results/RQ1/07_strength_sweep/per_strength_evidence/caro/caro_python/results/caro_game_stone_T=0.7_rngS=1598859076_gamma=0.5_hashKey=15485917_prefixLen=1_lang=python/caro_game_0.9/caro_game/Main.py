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
    
    # Canonical nine-move sequence for horizontal X win
    # Positions chosen to create a horizontal line of 5 X's starting at (7, 3)
    moves = [
        (7, 3),  # X places at (7, 3) - 1st move
        (7, 4),  # O places at (7, 4) - 2nd move
        (7, 2),  # X places at (7, 2) - 3rd move
        (7, 5),  # O places at (7, 5) - 4th move
        (7, 1),  # X places at (7, 1) - 5th move
        (7, 6),  # O places at (7, 6) - 6th move
        (7, 0),  # X places at (7, 0) - 7th move
        (7, 7),  # O places at (7, 7) - 8th move
        (7, 8),  # X places at (7, 8) - 9th move (wins)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")