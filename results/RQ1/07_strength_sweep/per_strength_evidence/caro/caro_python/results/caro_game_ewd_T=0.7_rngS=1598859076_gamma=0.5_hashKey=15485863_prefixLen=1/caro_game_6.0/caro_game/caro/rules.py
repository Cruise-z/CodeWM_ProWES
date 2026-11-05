"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a continuous line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (right)
    - Vertical (down)
    - Diagonal down-right
    - Diagonal up-right

    The function considers the newly placed stone as the center and counts
    outward from it in each direction, ensuring that it counts include the
    stone placed at (row, col).

    Args:
        board: The game board where the move is being checked
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was just placed

    Returns:
        True if placing the stone forms five or more contiguous stones,
        False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    # Define four primary directions to scan
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction (dr, dc)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count in the negative direction (-dr, -dc)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If any direction reaches five or more, we have a win
        if count >= 5:
            return True

    return False