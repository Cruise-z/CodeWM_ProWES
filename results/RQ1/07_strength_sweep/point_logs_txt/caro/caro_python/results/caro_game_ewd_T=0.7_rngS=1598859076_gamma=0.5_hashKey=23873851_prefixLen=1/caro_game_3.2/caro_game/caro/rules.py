"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a move results in a win
by checking for five or more stones in a line in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) to see if the newly placed stone completes a line
    of five or more stones belonging to the same player.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if placing the stone creates a line of five or more stones,
        False otherwise.
    """
    # Four directional vectors: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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