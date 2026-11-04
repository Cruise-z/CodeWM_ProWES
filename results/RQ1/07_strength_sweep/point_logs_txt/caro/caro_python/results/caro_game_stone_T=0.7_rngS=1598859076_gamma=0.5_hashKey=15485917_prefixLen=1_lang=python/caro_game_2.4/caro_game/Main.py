"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that leads to X win
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5),
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8)  # This should result in a horizontal win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")