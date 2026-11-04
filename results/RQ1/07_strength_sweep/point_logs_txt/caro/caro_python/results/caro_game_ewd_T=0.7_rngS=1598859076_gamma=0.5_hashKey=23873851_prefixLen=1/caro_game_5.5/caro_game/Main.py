"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from .caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after the demo sequence completes.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal win pattern:
    # X: (7,3), (7,4), (7,5), (7,6), (7,7) - first 5 moves
    # O: (6,3), (6,4), (6,5), (6,6), (6,7) - first 5 moves
    # X: (7,8) - wins on 9th move
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (6, 3),  # O first
        (7, 4),  # X second
        (6, 4),  # O second
        (7, 5),  # X third
        (6, 5),  # O third
        (7, 6),  # X fourth
        (6, 6),  # O fourth
        (7, 7),  # X fifth (before winning move)
        (6, 7),  # O fifth (before winning move)
        (7, 8),  # X sixth (winning move, creates horizontal line of 5) - move number 9
    ]
    
    # Execute moves
    for row, col in moves[:9]:
        game.move(row, col)
    
    return game
    

if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")