"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal sequence to achieve X win
    moves = [
        (7, 4), (8, 4),  # O places vertically to block
        (7, 3), (8, 3),  # O places vertically to block
        (7, 2), (8, 2),  # O places vertically to block
        (7, 1), (8, 1),  # O places vertically to block
        (7, 0),          # X wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    game = run_demo()
    print(f"Status: {game.status().value}")