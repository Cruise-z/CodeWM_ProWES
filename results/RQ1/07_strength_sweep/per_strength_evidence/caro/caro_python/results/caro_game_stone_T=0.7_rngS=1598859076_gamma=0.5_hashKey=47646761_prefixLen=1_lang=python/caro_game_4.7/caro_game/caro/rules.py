"""
Pure rule implementations for the Caro game.

This module contains the rule functions that implement the core gameplay
logic, specifically the win condition detection.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at (row, col) results in a win.

    A win occurs when there are five or more stones of the same type
    aligned in a straight line (horizontally, vertically, or diagonally).

    This function checks all four principal directions:
    - Horizontal (left-to-right)
    - Vertical (top-to-bottom)
    - Diagonal down-right (top-left to bottom-right)
    - Diagonal up-right (bottom-left to top-right)

    Args:
        board: The game board to check.
        row: The row index of the new stone placement.
        col: The column index of the new stone placement.
        player: The player whose stone is being placed.

    Returns:
        True if the new stone creates a continuous line of at least 5 stones,
        False otherwise.

    Note:
        This function assumes that (row, col) is valid and unoccupied.
        It does not perform any validation of these preconditions.
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) representing movement vectors
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for row_delta, col_delta in directions:
        # Count stones in the forward direction
        forwards = 1  # Start with 1 for the new stone
        current_row, current_col = row + row_delta, col + col_delta
        
        while board.in_bounds(current_row, current_col) and \
              board.get_cell(current_row, current_col) == player:
            forwards += 1
            current_row += row_delta
            current_col += col_delta
        
        # Count stones in the backward direction
        backwards = 0
        current_row, current_col = row - row_delta, col - col_delta
        
        while board.in_bounds(current_row, current_col) and \
              board.get_cell(current_row, current_col) == player:
            backwards += 1
            current_row -= row_delta
            current_col -= col_delta
        
        # Total count includes the new stone, forward count, and backward count
        total = forwards + backwards
        
        if total >= 5:
            return True
    
    return False