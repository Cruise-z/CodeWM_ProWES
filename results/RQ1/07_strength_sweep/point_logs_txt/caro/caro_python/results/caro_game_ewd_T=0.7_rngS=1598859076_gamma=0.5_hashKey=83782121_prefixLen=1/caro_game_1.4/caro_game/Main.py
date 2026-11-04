"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default size (15x15) and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve a horizontal win for X
    # These coordinates are chosen to create a horizontal line of 5 X's
    # and then continue to make a winning move on the 9th turn
    moves = [
        (7, 3),  # X places at (7, 3)
        (8, 3),  # O places at (8, 3)
        (7, 4),  # X places at (7, 4)
        (8, 4),  # O places at (8, 4)
        (7, 5),  # X places at (7, 5)
        (8, 5),  # O places at (8, 5)
        (7, 6),  # X places at (7, 6)
        (8, 6),  # O places at (8, 6)
        (7, 7),  # X places at (7, 7) - completes 5-in-a-row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")