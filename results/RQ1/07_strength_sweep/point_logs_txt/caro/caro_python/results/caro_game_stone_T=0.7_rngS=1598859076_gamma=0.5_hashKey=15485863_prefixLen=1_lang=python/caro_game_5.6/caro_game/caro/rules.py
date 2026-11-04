"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    The function counts including the newly placed stone at (row, col).

    Args:
        board: The game board object.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was placed.

    Returns:
        True if a continuous line of 5 or more stones (including the new one)
        exists in any of the four directions, False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    # Define the four directions to check
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    # Count in each direction
    for dx, dy in directions:
        count = 1  # Counting the new stone

        # Count in the positive direction
        x, y = row + dx, col + dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x += dx
            y += dy

        # Count in the negative direction
        x, y = row - dx, col - dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x -= dx
            y -= dy

        if count >= 5:
            return True

    return False