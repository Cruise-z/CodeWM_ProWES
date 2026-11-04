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
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates form a horizontal line of 5 stones for Player X
    moves = [
        (7, 5),  # First move
        (7, 6),  # Second move
        (7, 7),  # Third move
        (7, 8),  # Fourth move
        (7, 9),  # Fifth move
        (7, 4),  # Sixth move (blocking O)
        (6, 5),  # Seventh move (O)
        (6, 6),  # Eighth move (O)
        (7, 10), # Ninth move (X wins horizontally)
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()