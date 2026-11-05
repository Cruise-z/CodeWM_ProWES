"""Pure rule implementations for the Caro game."""
from typing import List
from .board import Board
from .types import Player


def _count_in_direction(
    board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int
) -> int:
    """Count consecutive cells in a given direction including the start cell.
    
    Args:
        board: The board to check.
        row: Starting row index.
        col: Starting column index.
        player: The player whose stones to count.
        delta_row: Row increment per step.
        delta_col: Column increment per step.
        
    Returns:
        Number of consecutive cells (including starting cell) matching player in that direction.
    """
    count = 1  # Start count at 1 because we're including current cell
    
    # Check forward
    current_row, current_col = row + delta_row, col + delta_col
    while (
        board.in_bounds(current_row, current_col)
        and board.get_cell(current_row, current_col) is player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col

    # Check backward (inverted direction)
    current_row, current_col = row - delta_row, col - delta_col
    while (
        board.in_bounds(current_row, current_col)
        and board.get_cell(current_row, current_col) is player
    ):
        count += 1
        current_row -= delta_row
        current_col -= delta_col

    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates at least five connected stones.

    Checks in four primary directions:
    - Horizontal
    - Vertical  
    - Diagonal down-right
    - Diagonal up-right

    Args:
        board: The board containing the game state.
        row: The row index of the new move.
        col: The column index of the new move.
        player: The player who just made a move.
        
    Returns:
        True if there are at least 5 stones connected in any of the 4 directions,
        False otherwise.

    Note:
        This function assumes the move has already been played and the cell is occupied
        by the player in question. This is typically used immediately after placing a stone.
        It only considers four primary directions from the new stone.
        It is a pure function - will have identical behavior for same parameters,
        no side effect, does not read external mutable variables, etc.
    """
    # All primary directions in tuple format (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right  
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each primary axis, check if we have at least 5 stones connected
    # (which would include our new stone)
    for delta_row, delta_col in directions:
        count = _count_in_direction(board, row, col, player, delta_row, delta_col)
        if count >= 5:
            return True
            
    return False