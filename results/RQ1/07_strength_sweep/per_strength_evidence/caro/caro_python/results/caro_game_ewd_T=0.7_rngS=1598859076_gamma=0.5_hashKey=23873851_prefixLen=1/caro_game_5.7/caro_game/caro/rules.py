"""Pure rules for win detection in Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    Checks horizontally, vertically, and both diagonals.
    
    Args:
        board: The game board.
        row: The row index where the stone is being placed.
        col: The column index where the stone is being placed.
        player: The player whose stone is being placed.
    
    Returns:
        True if a line of 5 or more stones is formed, False otherwise.
    """
    # Four directional offsets: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
        
        # Check backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
        
        if count >= 5:
            return True
    
    return False