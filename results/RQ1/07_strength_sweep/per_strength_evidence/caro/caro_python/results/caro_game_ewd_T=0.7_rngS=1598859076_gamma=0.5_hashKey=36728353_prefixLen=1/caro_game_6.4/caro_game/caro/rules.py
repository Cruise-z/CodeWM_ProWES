"""Pure rules implementation for the Caro game logic.

This module contains the win detection logic that determines if a given move
creates five or more stones in a row in any of the four primary directions
(horizontally, vertically, diagonally down-right, and diagonally up-right).
"""

from typing import Optional

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    This function examines all four primary directions from the newly placed stone:
        - Horizontal (0, 1): left to right
        - Vertical (1, 0): top to bottom
        - Diagonal Down-Right (1, 1): upper-left to lower-right
        - Diagonal Up-Right (-1, 1): lower-left to upper-right

    Args:
        board (Board): The game board instance.
        row (int): The horizontal position (0-based index) to check.
        col (int): The vertical position (0-based index) to check.
        player (Player): The player who placed the stone at the specified coordinates.

    Returns:
        bool: True if the placed stone results in a sequence of five or more stones,
            including the placed stone itself; False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone at row, col
        
        # Forward direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Backward direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False