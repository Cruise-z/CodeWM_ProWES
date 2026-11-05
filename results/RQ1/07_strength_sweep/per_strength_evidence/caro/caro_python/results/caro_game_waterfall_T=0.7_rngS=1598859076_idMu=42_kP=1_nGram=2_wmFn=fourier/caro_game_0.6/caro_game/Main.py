"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves are designed to create a horizontal line of 5 X's
    # Positions: (7, 0) through (7, 4) for X, then (7, 5) through (7, 8) for O
    # This results in a win for X on the 9th move at (7, 8)
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - This should result in a win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()