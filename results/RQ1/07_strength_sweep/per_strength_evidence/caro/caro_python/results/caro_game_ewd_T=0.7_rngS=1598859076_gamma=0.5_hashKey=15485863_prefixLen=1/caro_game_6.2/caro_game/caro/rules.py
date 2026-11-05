"""Pure rule implementation for detecting wins in the Caro game."""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a player token at (row, col) forms a line of five or more stones.

    Checks all four primary directions:
    - horizontal: (0, 1)
    - vertical: (1, 0)
    - diagonal down-right: (1, 1)
    - diagonal up-right: (-1, 1)

    The function considers the newly placed stone as the center point of potential
    lines and counts in both positive and negative directions.

    Args:
        board: The game board where the token was placed.
        row: The row coordinate where the token was placed.
        col: The column coordinate where the token was placed.
        player: The player whose token was placed.

    Returns:
        True if there's at least a continuous line of five tokens of the same player
        in any direction including the newly placed one. False otherwise.
    """
    if not board.in_bounds(row, col) or board.get_cell(row, col) != player:
        return False

    # Define four primary directions to search
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count starting stone

        # Search forward and backward along the direction
        for sign in [1, -1]:
            step = 1
            while True:
                r = row + sign * step * dr
                c = col + sign * step * dc

                if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                    break
                count += 1
                step += 1

        # Early termination if we've found 5 or more
        if count >= 5:
            return True

    return False