"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won by forming
a contiguous line of five or more stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.
    
    This function examines the four principal directions from the newly placed
    stone to count how many consecutive stones belonging to the same player exist,
    including the newly placed one. It returns True if the count reaches 5 or more.
    
    The four directions checked are:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right (bottom-right to top-left)
    - Diagonal up-right (top-right to bottom-left)
    
    Args:
        board: The board instance containing the current game state.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.
        
    Returns:
        True if a line of 5 or more stones exists in any of the four directions;
        False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the newly placed one
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone
        
        # Count stones in the positive direction (e.g., right from (row, col))
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the negative direction (e.g., left from (row, col))
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False