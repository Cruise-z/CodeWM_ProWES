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
    there are at least 5 stones in any direction.

    Args:
        board: The game board instance
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player (X or O) whose stone was just placed

    Returns:
        True if there are at least 5 stones in any direction forming a continuous line,
        False otherwise
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself

        # Count in the positive direction (starting from the placed stone)
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col

        # Count in the negative direction (opposite to the placed stone)
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found 5 or more consecutive stones (including the placed one),
        # then this is a win
        if count >= 5:
            return True

    return False