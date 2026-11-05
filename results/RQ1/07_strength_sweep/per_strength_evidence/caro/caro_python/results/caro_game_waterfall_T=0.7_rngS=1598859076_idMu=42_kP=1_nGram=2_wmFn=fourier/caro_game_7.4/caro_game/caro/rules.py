"""Pure rules implementation for Caro game."""

from typing import List

from .board import Board
from .types import Player


def _count_consecutive(board: Board, row: int, col: int, dx: int, dy: int, player: Player) -> int:
    """Count consecutive stones in a direction from a starting position.
    
    Args:
        board: The game board instance.
        row: Starting row position.
        col: Starting column position.
        dx: Direction delta for rows (0, 1, -1).
        dy: Direction delta for columns (0, 1, -1).
        player: Player whose stones to count.
        
    Returns:
        Number of consecutive stones including the starting position.
    """
    count = 1  # Count the current stone
    # Check in forward direction
    r, c = row + dx, col + dy
    while board.in_bounds(r, c) and board.get_cell(r, c) == player:
        count += 1
        r, c = r + dx, c + dy
        
    # Check in reverse direction
    r, c = row - dx, col - dy
    while board.in_bounds(r, c) and board.get_cell(r, c) == player:
        count += 1
        r, c = r - dx, c - dy
        
    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in a line of 5+ consecutive stones.
    
    This checks in four primary directions:
    - Horizontal (0, 1): left to right
    - Vertical (1, 0): top to bottom  
    - Diagonal down-right (1, 1): top-left to bottom-right
    - Diagonal up-right (-1, 1): bottom-left to top-right
    
    Args:
        board: The game board instance.
        row: The row position where the new stone is placed.
        col: The column position where the new stone is placed.
        player: The player whose stones we're counting.
        
    Returns:
        True if there are 5 or more consecutive stones in any of the four directions, 
        False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: List[tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each directional axis, count the number of connected pieces (including the new piece)  
    return any(_count_consecutive(board, row, col, dx, dy, player) >= 5 for dx, dy in directions)