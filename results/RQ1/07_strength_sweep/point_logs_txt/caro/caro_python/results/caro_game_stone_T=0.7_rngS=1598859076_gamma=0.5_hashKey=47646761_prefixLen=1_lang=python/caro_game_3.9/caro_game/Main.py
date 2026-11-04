"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves that results in
    a horizontal win for Player X on the ninth move. It returns the
    game object in its final state for inspection by tests.

    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Should win here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")