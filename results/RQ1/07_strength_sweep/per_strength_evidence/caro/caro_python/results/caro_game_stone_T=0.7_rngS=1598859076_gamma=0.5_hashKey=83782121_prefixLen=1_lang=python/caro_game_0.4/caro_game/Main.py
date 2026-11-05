"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These coordinates create a horizontal line of X's
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 5),  # O plays at (7,5)
        (7, 7),  # X plays at (7,7)
        (7, 4),  # O plays at (7,4)
        (7, 8),  # X plays at (7,8)
        (7, 3),  # O plays at (7,3)
        (7, 9),  # X plays at (7,9)
        (7, 2),  # O plays at (7,2)
        (7, 10), # X plays at (7,10) - This completes 5 in a row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()