"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from .caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieves horizontal win for Player X
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 2),  # X places at (7,2)
    (7, 1),  # O places at (7,1)
    (7, 3),  # X places at (7,3)
    (7, 0),  # O places at (7,0)
    (7, 4),  # X places at (7,4)
    (6, 0),  # O places at (6,0)
    (7, 5),  # X places at (7,5)
    (6, 1),  # O places at (6,1)
    (7, 6),  # X places at (7,6) - This should cause X to win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.

    Returns:
        The CaroGame instance after executing the sequence,
        which should end with X winning.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Perform the exact canonical nine-move sequence
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().name}")