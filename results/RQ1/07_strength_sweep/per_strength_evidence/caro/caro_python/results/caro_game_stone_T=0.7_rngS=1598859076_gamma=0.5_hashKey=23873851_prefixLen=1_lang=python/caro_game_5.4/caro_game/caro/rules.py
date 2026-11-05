"""Pure rules for win detection in the Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks horizontally, vertically, and both diagonals for contiguous lines
    that include the newly placed stone. Counts the stone at (row, col) itself.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the four directions,
        False otherwise.
    """
    # Four directional offsets: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in negative direction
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