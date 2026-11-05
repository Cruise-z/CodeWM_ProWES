"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The game state after the nine moves have been executed.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates form a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X first move
        (7, 7),  # O second move
        (7, 5),  # X third move
        (7, 8),  # O fourth move
        (7, 4),  # X fifth move
        (7, 9),  # O sixth move
        (7, 3),  # X seventh move
        (7, 10), # O eighth move
        (7, 2),  # X ninth move - this creates a horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()