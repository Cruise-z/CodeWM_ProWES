"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal line of five X's starting at (7, 0),
    then places O's to block and create a win condition on the ninth move.
    This demonstrates the game mechanics and win detection.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X going first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # on row 7, then block O's appropriately
    moves = [
        (7, 0),  # X places at (7, 0)
        (6, 0),  # O places at (6, 0)
        (7, 1),  # X places at (7, 1)
        (6, 1),  # O places at (6, 1)
        (7, 2),  # X places at (7, 2)
        (6, 2),  # O places at (6, 2)
        (7, 3),  # X places at (7, 3)
        (6, 3),  # O places at (6, 3)
        (7, 4),  # X places at (7, 4) - wins!
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demonstration
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")