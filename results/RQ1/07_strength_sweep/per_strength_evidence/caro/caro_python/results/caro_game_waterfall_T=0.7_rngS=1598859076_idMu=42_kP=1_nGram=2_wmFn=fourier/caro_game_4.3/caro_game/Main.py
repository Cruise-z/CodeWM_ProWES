"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieve a horizontal X win
_CANONICAL_MOVES: List[tuple[int, int]] = [
    (7, 6),  # X places first stone
    (7, 7),  # O places second stone
    (7, 5),  # X places third stone
    (7, 8),  # O places fourth stone
    (7, 4),  # X places fifth stone
    (7, 9),  # O places sixth stone
    (7, 3),  # X places seventh stone
    (7, 10),  # O places eighth stone
    (7, 2),  # X places ninth stone - horizontal win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final CaroGame state after the demo.
    """
    # Initialize game with default parameters
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play the exact canonical sequence
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")