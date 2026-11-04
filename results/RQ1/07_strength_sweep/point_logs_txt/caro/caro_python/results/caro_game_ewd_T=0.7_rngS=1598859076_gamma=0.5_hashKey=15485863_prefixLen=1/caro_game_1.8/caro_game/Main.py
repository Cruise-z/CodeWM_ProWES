"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    This function is designed to be deterministic and standalone.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # The sequence is designed such that no player wins before the ninth move
    moves = [
        (7, 4),  # X plays first
        (7, 5),  # O plays second
        (7, 3),  # X plays third
        (7, 6),  # O plays fourth
        (7, 2),  # X plays fifth
        (7, 7),  # O plays sixth
        (7, 1),  # X plays seventh
        (7, 8),  # O plays eighth
        (7, 0),  # X plays ninth - this creates a horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status exactly once as required
    print(f"Status: {final_game.status().value}")