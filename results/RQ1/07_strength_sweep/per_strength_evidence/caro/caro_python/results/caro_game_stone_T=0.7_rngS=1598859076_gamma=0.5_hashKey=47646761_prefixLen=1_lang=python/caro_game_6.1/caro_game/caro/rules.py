"""
Pure rules implementation for the Caro game.

This module contains the rule functions that implement the win condition
for the Caro game. The primary rule is that a player wins by getting
five or more stones in a row in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.
    
    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the specified position to see if there are
    five or more stones of the same type in a continuous line, including
    the newly placed stone at (row, col).

    Args:
        board: The game board being checked.
        row: The zero-based row index of the cell where the new stone is placed.
        col: The zero-based column index of the cell where the new stone is placed.
        player: The player whose stone is being placed.
        
    Returns:
        True if the new stone creates five or more contiguous stones in
        any direction, False otherwise.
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
        count = 1  # Include the new stone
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
            
        # If we found five or more stones in a row, return True
        if count >= 5:
            return True
            
    return False