"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining if
a move resulted in a winning configuration, specifically
detecting five or more contiguous stones in a straight line
in any of the four principal directional axes.
"""

from typing import final
from .board import Board
from .types import Player


@final
def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placing a stone triggers a win condition.

    This rule checks if adding the specified player's stone
    to the board position (row, col) results in a continuous
    sequence (line) containing at least five stones in a straight
    line in one of the four principal axes: horizontally,
    vertically, or along two diagonals.

    A win is defined as having at least 5 stones in a continuous
    sequence in one of these axes, including the most recently
    placed one at (row, col).

    This check is performed strictly after placing the new stone,
    meaning the board must contain the new stone before invoking
    this check.

    This rule is pure - no side-effects or dependencies beyond
    Board and Player types.

    Arguments:
        board: The game board to evaluate.
        row: The zero-based row index of the latest placement.
        col: The zero-based column index of the latest placement.
        player: The player whose stone is being placed.

    Returns:
        True if at least 5 stones of the same type are found
        in a continuous straight-line pattern including
        position (row, col), otherwise False.
    """
    if not board.in_bounds(row, col):
        # This should generally not be reachable due
        # to earlier game validations, however we defensively
        # check for safety.
        return False

    if board.get_cell(row, col) != player:
        # Again, defensive programming.
        # This indicates a game rule error if reached.
        return False

    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal (↓-right)
        (-1, 1),  # Antidiagonal (↑-right)
    ]

    for dr, dc in directions:
        # Count stones in the forward direction from (row, col)
        cnt_forward = 1  # Include current placement
        current_row, current_col = row + dr, col + dc
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            cnt_forward += 1
            current_row += dr
            current_col += dc

        # Count stones in the backward direction from (row, col)
        cnt_backward = 0
        current_row, current_col = row - dr, col - dc
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            cnt_backward += 1
            current_row -= dr
            current_col -= dc

        # Total count in this axis includes current plus both directions
        total_count = cnt_backward + cnt_forward
        if total_count >= 5:
            return True

    return False