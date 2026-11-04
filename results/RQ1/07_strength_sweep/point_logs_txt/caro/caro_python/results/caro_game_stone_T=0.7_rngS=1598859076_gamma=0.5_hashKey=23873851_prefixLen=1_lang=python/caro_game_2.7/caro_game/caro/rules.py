"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won
by placing their fifth stone in a continuous line in any of the four
principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) from the newly placed stone to see
    if there are at least five stones in a continuous line including the placed
    stone. The count includes the newly placed stone itself.

    Args:
        board: The game board to analyze.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if the player has five or more stones in a line through the
        specified position, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
    
    return False