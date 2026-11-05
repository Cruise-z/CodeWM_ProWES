"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) forms a line of five or more stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    The function counts including the newly placed stone and determines if
    the resulting continuous line has a length >= 5.

    Args:
        board: The game board object.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player placing the stone.

    Returns:
        True if a continuous line of five or more stones is formed, False otherwise.
    """
    # Define four direction vectors (dx, dy)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dx, dy in directions:
        count = 1  # Count the new stone itself

        # Count in the positive direction (dx, dy)
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy

        # Count in the negative direction (-dx, -dy)
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy

        # If we have at least 5 stones in this direction, we have a win
        if count >= 5:
            return True

    return False