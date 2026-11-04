"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # Positions: (row, col) for Player.X
    moves = [
        (7, 5),  # X plays at center-left
        (7, 6),  # O plays adjacent
        (7, 7),  # X plays next
        (7, 8),  # O plays adjacent
        (7, 9),  # X plays next
        (7, 10), # O plays adjacent
        (7, 11), # X plays next
        (7, 12), # O plays adjacent
        (7, 13), # X plays last to win horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()