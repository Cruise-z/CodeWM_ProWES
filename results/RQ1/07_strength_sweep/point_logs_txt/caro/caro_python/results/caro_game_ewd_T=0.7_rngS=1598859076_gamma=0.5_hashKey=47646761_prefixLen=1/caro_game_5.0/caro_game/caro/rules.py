"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule functions, specifically the
implementation of the win condition checking logic. The functions in this
module are pure, meaning they have no side effects and always return
deterministic results based solely on their inputs.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.
    
    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to count how many stones
    in a continuous line include the current position. A win occurs if this
    count reaches five or more stones in a row.
    
    Args:
        board: The game board to check.
        row: The zero-based row index of the new stone placement.
        col: The zero-based column index of the new stone placement.
        player: The player whose stone is being placed.
        
    Returns:
        bool: True if placing the player's stone at (row, col) results in
              having five or more stones in a continuous line in any direction,
              False otherwise.
              
    Note:
        This function assumes that (row, col) is valid and occupied by the
        specified player. It does NOT perform any validation of these
        parameters and relies on the caller to ensure correctness.
        This function is pure and side-effect free; it only reads from
        the board and does not modify any state.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (1, -1)   # Diagonal down-left
    ]
    
    # For each direction, count consecutive stones including the current one
    for dr, dc in directions:
        count = 1  # Start with the current stone
        
        # Count stones in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a line, it's a win
        if count >= 5:
            return True
            
    return False