"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for X
    # Starting from row 7, col 3 (arbitrary but consistent with typical board coordinates)
    moves: List[tuple[int, int]] = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 0),  # O
        (7, 6),  # X
        (6, 0),  # O
        (7, 7),  # X - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute canonical demo and get result
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")