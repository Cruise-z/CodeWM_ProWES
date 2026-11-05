"""
Pure rule implementation for the Caro game.

This module contains the rule logic for determining if a player has
won by placing their fifth consecutive stone in any of the four
principal directions (horizontal, vertical, diagonal down-right,
diagonal up-right).
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This function checks all four principal directions from the given position
    to see if the player has five or more consecutive stones including the
    newly placed one. The function counts the stones in each direction,
    starting from (row, col) and extending in both directions along that line.

    Args:
        board: The game board to analyze.
        row: The row coordinate of the recently placed stone.
        col: The column coordinate of the recently placed stone.
        player: The player whose stone was just placed.

    Returns:
        True if the player has five or more consecutive stones in any
        of the four principal directions, False otherwise.
    """
    # Check all four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the placed stone itself
        cur_row, cur_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(cur_row, cur_col)
            and board.get_cell(cur_row, cur_col) == player
        ):
            count_forward += 1
            cur_row += delta_row
            cur_col += delta_col

        # Count stones in the backward direction
        count_backward = 0
        cur_row, cur_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(cur_row, cur_col)
            and board.get_cell(cur_row, cur_col) == player
        ):
            count_backward += 1
            cur_row -= delta_row
            cur_col -= delta_col

        # Total count includes the placed stone plus both directions
        total_count = count_forward + count_backward
        if total_count >= 5:
            return True

    return False