"""Pure rules implementation for Caro game win detection.

This module contains the core win detection logic for the Caro game,
specifically the has_five_or_more function that checks if a move results
in a win by forming five or more consecutive stones in any of the four
principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the newly
    placed stone to see if there are 5 or more consecutive stones of
    the same player, including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was just placed.

    Returns:
        True if the placement results in a win (5 or more consecutive stones),
        False otherwise.

    Note:
        This function assumes that the move is valid (within bounds and
        on an empty cell) and does not perform any validation itself.
        It only checks the win condition.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the placed one
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in a line, it's a win
        if count >= 5:
            return True
            
    return False