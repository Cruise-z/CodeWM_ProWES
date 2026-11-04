"""Pure rules implementation for Caro game."""

from typing import List

from .board import Board
from .types import Player


def _count_consecutive(board: Board, start_row: int, start_col: int, delta_row: int, delta_col: int, player: Player) -> int:
    """Count consecutive stones of the same player in a given direction.

    Args:
        board: The board to check.
        start_row: Starting row index.
        start_col: Starting column index.
        delta_row: Row delta for direction (0, 1, -1).
        delta_col: Column delta for direction (0, 1, -1).
        player: The player to count consecutive stones for.

    Returns:
        Number of consecutive stones including the starting position.
    """
    count = 0
    row, col = start_row, start_col
    
    # Count forward in the given direction
    while board.in_bounds(row, col) and board.get_cell(row, col) == player:
        count += 1
        row += delta_row
        col += delta_col
        
    return count


def _check_direction(board: Board, row: int, col: int, delta_row: int, delta_col: int, player: Player) -> bool:
    """Check if there are five or more stones in a particular direction.

    Args:
        board: The board to check.
        row: The row index of the last placed stone.
        col: The column index of the last placed stone.
        delta_row: The row direction delta (0, 1, -1).
        delta_col: The column direction delta (0, 1, -1).
        player: The player to check.

    Returns:
        True if there are >= 5 stones in a line in this direction, False otherwise.
    """
    # Count in each direction from the last placed position
    # Forward and backward are counted as the same sequence,
    # but we avoid double counting the current position
    consecutive = 1 + _count_consecutive(board, row + delta_row, col + delta_col, delta_row, delta_col, player)
    return consecutive >= 5


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if the most recently played move created a line of 5 or more stones.

    This checks all four directions:
    - Horizontal: (0, 1)
    - Vertical: (1, 0)
    - Diagonal down-right: (1, 1)
    - Diagonal up-right: (-1, 1)

    Args:
        board: The board where the last move was played.
        row: The row index of the last placed move.
        col: The column index of the last placed move.
        player: The player who played the last move.

    Returns:
        Whether the last placed move created 5+ consecutive stones.
    """
    directions = [
        (0, 1),  # Horizontal Right  
        (1, 0),  # Vertical Down
        (1, 1),  # Diagonal Down-Right
        (-1, 1),  # Diagonal Up-Right
    ]
    
    return any(_check_direction(board, row, col, delta_row, delta_col, player)
               for delta_row, delta_col in directions)