"""Pure rules implementation for Caro game logic.

This module contains pure functions that define the win condition
of the Caro game without side effects.
"""

from typing import Optional, Tuple
from .types import Player
from .board import Board


def _count_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player
) -> int:
    """Count consecutive stones in one direction including the starting point.

    Args:
        board: Board instance for game grid access.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1).
        delta_col: Directional change in columns (0, 1, or -1).
        player: Player whose stones to count.

    Returns:
        Number of consecutive stones in this direction including the starting point.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while board.in_bounds(current_row, current_col) and \
          board.get_cell(current_row, current_col) == player:
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count


def _check_directions(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """Check if the player wins in one of the principal directions.

    Args:
        board: Board instance for game grid access.
        row: Current move's row.
        col: Current move's col.
        player: Player making the current move.

    Returns:
        True if five or more stones form a连珠 in one of the directions.
    """

    directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal right-down
        (-1, 1)  # Diagonal right-up
    ]

    for delta_row, delta_col in directions:
        forward_count = _count_direction(board, row, col, delta_row, delta_col, player)
        reverse_row = row - delta_row
        reverse_col = col - delta_col
        reverse_count = _count_direction(board, reverse_row, reverse_col, -delta_row, -delta_col, player)
    
        if forward_count + reverse_count - 1 >= 5:
            return True
    
    return False


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if the player wins (has at least five consecutive stones) on this board.

    This is the key rule function for determining win conditions in Caro.

    Args:
        board: Board state.
        row: Current move's row.
        col: Current move's col.
        player: Player making the current move.

    Returns:
        True if the player wins with their new stone placed; False otherwise.
    """

    return _check_directions(board, row, col, player)