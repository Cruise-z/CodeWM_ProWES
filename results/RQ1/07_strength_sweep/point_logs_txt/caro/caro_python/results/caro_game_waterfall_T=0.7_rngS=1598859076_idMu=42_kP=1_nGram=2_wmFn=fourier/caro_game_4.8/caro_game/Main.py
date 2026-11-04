"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieve a horizontal X win
_CANONICAL_MOVES: List[tuple[int, int]] = [
    (7, 2),  # X places first stone
    (7, 1),  # O places second stone
    (7, 3),  # X places third stone
    (7, 0),  # O places fourth stone
    (7, 4),  # X places fifth stone
    (6, 2),  # O places sixth stone
    (7, 5),  # X places seventh stone
    (5, 2),  # O places eighth stone
    (7, 6),  # X places ninth stone - achieves horizontal win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final CaroGame state after the demo.
    """
    # Create a new Caro game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Play the predefined sequence of moves
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().name}")