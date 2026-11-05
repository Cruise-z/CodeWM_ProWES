"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 X's
    # The sequence is designed to have no win until the 9th move
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 4),  # X third move
        (7, 7),  # O fourth move
        (7, 3),  # X fifth move
        (7, 8),  # O sixth move
        (7, 2),  # X seventh move
        (7, 9),  # O eighth move
        (7, 1),  # X ninth move - creates 5-in-a-row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()