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
        delta_row: Row step (+1, 0, -1).
        delta_col: Column step (+1, 0, -1).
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


def _check_direction(board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int) -> bool:
    """Check if there are five or more stones in a direction from a given position.

    Args:
        board: The board to check.
        row: The row index of the position.
        col: The column index of the position.
        player: The player to check.
        delta_row: The row direction step (+1, 0, -1).
        delta_col: The column direction step (+1, 0, -1).

    Returns:
        True if there are five or more stones in a line in that direction, False otherwise.
    """
    # Check both ways: (negative, positive)
    forward = _count_consecutive(board, row, col, delta_row, delta_col, player)
    backward = _count_consecutive(board, row - delta_row, col - delta_col, -delta_row, -delta_col, player)
    total = forward + backward - 1  # Subtract 1 to avoid double counting the current stone
    return total >= 5


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if the given player wins by placing a stone at the specified position.

    This checks all four directions - horizontal, vertical, and two diagonals
    around the given position, to see if there are now five or more stones
    consecutively aligned with that position as the center.

    Args:
        board: The board to check.
        row: The row index of the position.
        col: The column index of the position.
        player: The player to check.

    Returns:
        True if the given player wins by placing a stone at (row, col), False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    if board.get_cell(row, col) != player:
        return False
        
    directions: List[tuple[int, int]] = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down  
        (1, 1),  # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]
    
    return any(_check_direction(board, row, col, player, delta_row, delta_col) for delta_row, delta_col in directions)