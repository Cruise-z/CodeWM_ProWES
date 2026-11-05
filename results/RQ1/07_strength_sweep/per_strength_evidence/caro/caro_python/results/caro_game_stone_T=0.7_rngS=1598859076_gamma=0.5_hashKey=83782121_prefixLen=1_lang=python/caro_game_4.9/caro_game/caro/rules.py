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
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function evaluates whether the most recent move resulted in a win
    by checking all four principal directions from the placed stone:
    horizontal, vertical, and the two diagonals.

    Args:
        board: The game board to evaluate.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the move resulted in five or more consecutive stones in any
        of the four principal directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for dr, dc in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the newly placed stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_forward += 1
            r += dr
            c += dc

        # Count stones in the backward direction
        count_backward = 0
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_backward += 1
            r -= dr
            c -= dc

        # Total count includes the original stone plus both extensions
        total_count = count_forward + count_backward
        if total_count >= 5:
            return True

    return False