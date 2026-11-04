"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for X to win horizontally
    moves = [
        (7, 4),  # X first
        (7, 5),  # O second
        (7, 3),  # X third
        (7, 6),  # O fourth
        (7, 2),  # X fifth
        (7, 7),  # O sixth
        (7, 1),  # X seventh
        (7, 8),  # O eighth
        (7, 0),  # X ninth - horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status once and exit
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()