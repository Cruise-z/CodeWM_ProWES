"""Pure rules implementation for the Caro game.

This module contains the core game logic for determining if a move
results in a win by creating a line of five or more stones in any direction.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5+ stones.

    This function examines all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the newly
    placed stone to see if it forms a continuous line of at least five
    stones including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.

    Note:
        This function assumes that the move is valid and the cell at
        (row, col) contains the specified player's stone. It only checks
        the four principal directions and does not perform any validations
        on board boundaries or cell contents beyond what's needed for
        the win check.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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
            
        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True
            
    return False