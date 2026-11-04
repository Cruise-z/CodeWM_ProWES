"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule functions, specifically the win detection
logic that checks if a newly placed stone forms a winning sequence of five or more
consecutive stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a win condition.
    
    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to count how many consecutive
    stones of the same player exist, including the new stone itself. A win occurs
    if this count reaches five or more.
    
    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone placement.
        col: The zero-based column index of the new stone placement.
        player: The player whose stone is being placed.
        
    Returns:
        True if the new stone creates five or more consecutive stones in any
        of the four principal directions, False otherwise.
        
    Note:
        This function assumes the new stone is valid to place at (row, col),
        meaning the cell is within board bounds and unoccupied. The board's
        state should already reflect this new placement before calling.
        This function is pure and side-effect free - it only reads from
        the board and does not alter it.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (1, -1)   # Diagonal (down-left)
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Start with the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a row, player has won
        if count >= 5:
            return True
            
    return False