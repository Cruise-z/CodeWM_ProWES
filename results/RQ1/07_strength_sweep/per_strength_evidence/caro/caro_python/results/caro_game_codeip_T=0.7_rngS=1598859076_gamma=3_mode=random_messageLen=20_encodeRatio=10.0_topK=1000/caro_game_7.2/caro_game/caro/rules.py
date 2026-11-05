"""Pure win detection rules for the Caro game."""
from typing import List
from .board import Board
from .types import Player


def _count_in_direction(board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int) -> int:
    """Count consecutive cells in a given direction including the initial cell.
    
    Args:
        board: The board to check
        row: Starting row index
        col: Starting col index  
        player: The player to count
        delta_row: Directional row step (0, 1, or -1)
        delta_col: Directional col step (0, 1, or -1)
        
    Returns:
        Number of consecutive cells (including starting cell) matching player in that direction
    """
    count = 1  # Start count at 1 to include current cell
    current_row, current_col = row + delta_row, col + delta_col
    
    # Check in positive directional step 
    while (board.in_bounds(current_row, current_col) and 
           board.get_cell(current_row, current_col) == player):
        count += 1
        current_row += delta_row
        current_col += delta_col
        
    # Check in negative directional step 
    current_row, current_col = row - delta_row, col - delta_col 
    while (board.in_bounds(current_row, current_col) and 
           board.get_cell(current_row, current_col) == player):
        count += 1
        current_row -= delta_row
        current_col -= delta_col
        
    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates at least five connected stones.

    This function evaluates four primary directions:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right 
    - Diagonal up-right

    Args:
        board: The board containing the game state  
        row: The row where the new stone would go
        col: The column where the new stone would go
        player: The player placing the new stone

    Returns:
        True if there are five or more connected stones (horizontal, vertical
        or diagonal including newly added one), False otherwise
    """
    # Check all four directions 
    directions = [
        (0, 1),   # Horizontal right  
        (1, 0),   # Vertical down  
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each axis, count in both directions from the new stone 
    for delta_row, delta_col in directions:
        count = _count_in_direction(board, row, col, player, delta_row, delta_col)
        if count >= 5:
            return True
            
    return False