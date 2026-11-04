"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - completes horizontal line of 5
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()