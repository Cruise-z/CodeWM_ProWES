"""Pure rule implementations for the Caro game."""

from typing import List
from .board import Board
from .types import Player


def _count_in_direction(board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int) -> int:
    """Count consecutive cells in a given direction including the initial cell.
    
    Args:
        board: The board to check.
        row: Starting row index.
        col: Starting column index.
        player: The player whose stones to count.
        delta_row: Directional row step (0, 1, or -1).
        delta_col: Directional column step (0, 1, or -1).

    Returns:
        Number of consecutive cells (including starting cell) matching player in that direction.
    """
    count = 1  # Start count at 1 to include current cell
    current_row, current_col = row + delta_row, col + delta_col
    
    # Check forward along this diagonal
    while (board.in_bounds(current_row, current_col) and 
           board.get_cell(current_row, current_col) == player):
        count += 1
        current_row += delta_row
        current_col += delta_col
        
    # Check backward along this diagonal
    current_row, current_col = row - delta_row, col - delta_col
    while (board.in_bounds(current_row, current_col) and 
           board.get_cell(current_row, current_col) == player):
        count += 1
        current_row -= delta_row
        current_col -= delta_col

    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check whether placing a stone of `player` at (row, col) creates a line of five or more stones.

    This function checks all four primary directions:
    horizontal (0,1), vertical (1,0), and diagonals (1,1) and (-1,1).

    Args:
        board: The board containing the game state.
        row: The row where the new stone would be placed.
        col: The column where the new stone would be placed.
        player: The player placing the new stone.
        
    Returns:
        True if there are five or more consecutive cells (in any of four directions) 
        belonging to the player that include the cell at (row,col); false otherwise.

    Note:
        This function assumes that (row,col) is valid for the board and empty.
        It is the caller's responsibility to verify these conditions before calling.
    """
    # All direction vectors to check: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each primary axis, check if we have at least 5 stones connected
    # including our placed stone.
    # We don't double count, as each axis is checked independently.
    for delta_row, delta_col in directions:
        count = _count_in_direction(board, row, col, player, delta_row, delta_col)
        if count >= 5:
            return True
            
    return False