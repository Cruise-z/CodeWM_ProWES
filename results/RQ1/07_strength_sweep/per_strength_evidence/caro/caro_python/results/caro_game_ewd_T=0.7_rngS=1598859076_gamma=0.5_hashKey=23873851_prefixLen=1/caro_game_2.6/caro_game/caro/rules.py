"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won by forming
a contiguous line of five or more stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function checks all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to see if the newly placed stone
    forms a continuous line of at least five stones including itself.

    Args:
        board: The game board to analyze.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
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
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False