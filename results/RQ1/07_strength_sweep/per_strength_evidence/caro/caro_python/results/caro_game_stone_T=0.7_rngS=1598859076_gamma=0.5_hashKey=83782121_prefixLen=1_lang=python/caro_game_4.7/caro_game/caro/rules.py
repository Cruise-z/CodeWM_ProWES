"""
Pure rule implementation for the Caro game.

This module contains the rule logic for determining if a player has
won by placing their fifth consecutive stone in any of the four
principal directions (horizontal, vertical, diagonal down-right,
diagonal up-right).
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function evaluates whether the most recent move resulted in a win
    by checking all four principal directions (horizontal, vertical, and
    both diagonals) from the newly placed stone. The counting includes the
    newly placed stone itself.

    Args:
        board: The game board to evaluate.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the most recent move created a line with five or more stones,
        False otherwise.

    Raises:
        AssertionError: If the cell at (row, col) is not occupied by player
                        or if the coordinates are not valid.
    """
    # Verify preconditions
    assert board.in_bounds(row, col), "Coordinates must be within board bounds"
    assert board.get_cell(row, col) == player, "Cell must be occupied by the player"
    
    # Check four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for delta_row, delta_col in directions:
        count = 1  # Include the newest stone
        
        # Check in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (board.in_bounds(current_row, current_col) and
               board.get_cell(current_row, current_col) == player):
            count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Check in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (board.in_bounds(current_row, current_col) and
               board.get_cell(current_row, current_col) == player):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        if count >= 5:
            return True

    return False