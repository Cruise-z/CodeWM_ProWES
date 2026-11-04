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
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function evaluates all four principal directions (horizontal,
    vertical, and two diagonals) to determine if the most recent move
    results in a win condition (5 or more consecutive stones of the same player).

    Args:
        board: The game board to analyze.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the most recent move resulted in 5 or more consecutive stones
        in any direction, False otherwise.

    Note:
        This function assumes that (row, col) is a valid position and is
        already occupied by `player` (i.e., this is a legal move).
    """
    # Direction vectors for the four principal axes:
    # (row_delta, col_delta) for horizontal, vertical, and diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    # For each direction, count consecutive stones including the most recent one
    for delta_row, delta_col in directions:
        # Count in the forward direction
        count = 1  # Start with 1 to include current position
        
        # Check forward in the given direction
        check_row, check_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(check_row, check_col) and
            board.get_cell(check_row, check_col) == player
        ):
            count += 1
            check_row += delta_row
            check_col += delta_col
            
        # Check backward in the opposite direction
        check_row, check_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(check_row, check_col) and
            board.get_cell(check_row, check_col) == player
        ):
            count += 1
            check_row -= delta_row
            check_col -= delta_col
            
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True

    # If no direction has 5 or more stones, return False
    return False