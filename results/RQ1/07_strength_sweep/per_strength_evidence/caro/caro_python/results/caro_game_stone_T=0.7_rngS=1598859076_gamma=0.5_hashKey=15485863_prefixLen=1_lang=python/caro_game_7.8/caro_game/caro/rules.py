"""Pure rule implementation for detecting winning condition in Caro game.

This module contains the core logic for checking if a player has won
by forming five or more contiguous stones in any of the four cardinal directions.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms five or more contiguous stones.

    Checks all four primary directions (horizontal, vertical, and diagonals)
    for a continuous line including the newly placed stone.

    Args:
        board: The game board object containing the grid state
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was just played

    Returns:
        True if there are at least 5 contiguous stones belonging to player
        in any direction, False otherwise
    """
    if not board.in_bounds(row, col):
        return False

    # Define four directions: horizontal, vertical, and two diagonals
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_r, delta_c in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction
        current_row, current_col = row + delta_r, col + delta_c
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_r
            current_col += delta_c

        # Count in the negative direction
        current_row, current_col = row - delta_r, col - delta_c
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_r
            current_col -= delta_c

        # If five or more contiguous stones are found, return True
        if count >= 5:
            return True

    return False