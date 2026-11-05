"""
Pure game rule implementations for the Caro game.

This module contains functions that implement core gameplay logic
without any side effects or dependencies on orchestration layers.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    This function checks all four principal directions (horizontal,
    vertical, and two diagonals) from the specified position to count
    how many consecutive stones of the same player exist, including the
    stone being placed.

    A win occurs if any such sequence is five or more stones long.

    Args:
        board: The game board to check.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if this move forms a continuous sequence of at least five
        of the same player's stones in any direction, False otherwise.

    Notes:
        - Assumes that the cell at (row, col) is valid and unoccupied.
        - Does not perform any mutation.
        - Relies on the board's in_bounds and get_cell functions.
        - Direction vectors represent (row_offset, col_offset) for each axis.
    """
    # Direction vectors: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal (↘)
        (1, -1)   # Anti-diagonal (↙)
    ]

    # For each direction, count consecutive same-stones including the new one
    for dr, dc in directions:
        # Count in the forward direction
        count = 1  # Count the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found five or more stones in a line, return True
        if count >= 5:
            return True

    # If no direction has 5+ stones, return False
    return False