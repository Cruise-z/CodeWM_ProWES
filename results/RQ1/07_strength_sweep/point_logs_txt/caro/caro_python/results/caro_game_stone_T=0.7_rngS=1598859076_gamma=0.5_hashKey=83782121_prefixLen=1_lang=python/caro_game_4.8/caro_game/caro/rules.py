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

    This function evaluates whether the most recent move at (row, col)
    results in five or more consecutive stones belonging to player in
    any of the four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    Args:
        board: The game board to analyze.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the move resulted in five or more consecutive stones,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, count consecutive stones including the most recent one
    for dr, dc in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the most recent move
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

        # Total count includes the most recent move plus both directions
        total_count = count_forward + count_backward

        # If we find five or more stones in a row, the player wins
        if total_count >= 5:
            return True

    return False