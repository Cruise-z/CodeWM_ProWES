"""
Pure rule implementation for the Caro game.

This module provides the core game rule logic, specifically the win detection
algorithm that checks if a move creates a line of five or more stones
in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This function evaluates whether the most recent move forms a connected
    line of length >= 5 in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The game board to evaluate.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the move resulted in five or more consecutive stones
        in any direction, False otherwise.
    """
    # Check all four principal directions
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the most recent move
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_forward += 1
            current_row += delta_row
            current_col += delta_col

        # Count stones in the backward direction
        count_backward = 0
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_backward += 1
            current_row -= delta_row
            current_col -= delta_col

        # Total count is forward + backward + 1 (the placed stone)
        total_count = count_forward + count_backward
        if total_count >= 5:
            return True

    return False