"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule functions, specifically the win detection
logic that checks if a player has formed a continuous line of at least five stones
in any of the four principal directions (horizontal, vertical, diagonal down-right,
diagonal up-right) after placing a stone.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line of at least five stones.
    
    This function evaluates all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) from the newly placed stone to check
    if any direction contains five or more stones of the same player, including the
    stone being placed.
    
    Args:
        board (Board): The game board to evaluate.
        row (int): The zero-based row index of the cell where the player placed a stone.
        col (int): The zero-based column index of the cell where the player placed a stone.
        player (Player): The player whose stone was placed.
        
    Returns:
        bool: True if the player has formed a continuous line of at least five stones
              in any direction, False otherwise.
              
    Note:
        This function assumes that (row, col) is valid and occupied by the specified player.
        It does not perform any validation on inputs.
    """
    # Define the four principal directional offsets: 
    # (row_offset, col_offset) for horizontal, vertical, diag-down-right, diag-up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the current one
    for dr, dc in directions:
        # Count stones in the forward direction (including the new stone)
        count = 1  # Start with 1 to count the new stone itself
        
        # Forward direction (from placed stone)
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            
            # Break if out of bounds or different player
            if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                break
            count += 1
            
        # Backward direction (opposite of the forward direction)
        for i in range(1, 5):
            r = row - dr * i
            c = col - dc * i
            
            # Break if out of bounds or different player
            if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                break
            count += 1
            
        # If we found at least 5 stones in a line, return True
        if count >= 5:
            return True
            
    return False