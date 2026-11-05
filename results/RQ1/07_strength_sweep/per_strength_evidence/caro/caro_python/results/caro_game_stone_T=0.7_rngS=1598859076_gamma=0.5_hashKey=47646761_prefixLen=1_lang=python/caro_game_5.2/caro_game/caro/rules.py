"""
Pure rule definitions for the Caro game implementation.

This module contains the logic for determining if a player has won
by placing a stone that creates five or more contiguous stones
in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a win condition.
    
    A win is achieved when there are five or more contiguous stones
    belonging to the same player in any of the four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).
    
    This is a pure function that does not modify the board or have side effects.
    
    Args:
        board: The game board to evaluate.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player placing the stone.
        
    Returns:
        True if the move creates five or more contiguous stones in any direction,
        False otherwise.
        
    Note:
        This method assumes the move is valid (within bounds and on an empty cell)
        and does not perform any validation itself.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count how many stones belong to the player
    # in a continuous sequence including the new stone
    for dr, dc in directions:
        # Count stones in the forward direction (including the new stone)
        count = 1  # Start with 1 for the new stone
        
        # Forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a row, we have a winner
        if count >= 5:
            return True
            
    return False