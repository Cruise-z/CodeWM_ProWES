"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Prints the final game status once and exits.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (row, col) for horizontal alignment
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 4),  # X third move
        (7, 7),  # O fourth move
        (7, 3),  # X fifth move
        (7, 8),  # O sixth move
        (7, 2),  # X seventh move
        (7, 9),  # O eighth move
        (7, 1),  # X ninth move - wins horizontally
    ]
    
    # Execute the canonical moves
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()