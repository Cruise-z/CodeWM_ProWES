"""Pure rules for win detection in a Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. The count includes the newly placed stone.
    
    Args:
        board: The game board to analyze
        row: The row position where the stone was placed
        col: The column position where the stone was placed
        player: The player whose stone was placed
    
    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise
    
    Pre-condition:
        The cell (row, col) is assumed to already contain the player's stone.
        The board is guaranteed to have valid dimensions and the position is within bounds.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction (including the placed stone)
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check backward direction (including the placed stone)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found five or more stones in this line, declare win
        if count >= 5:
            return True
    
    return False