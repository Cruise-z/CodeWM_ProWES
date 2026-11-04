"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of five or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board to analyze.
        row: The row coordinate where the stone is placed.
        col: The column coordinate where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones belonging to the
        same player in any direction, False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Count includes the newly placed stone
        
        # Count in the positive direction (dx, dy)
        current_row, current_col = row + dx, col + dy
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += dx
            current_col += dy
            
        # Count in the negative direction (-dx, -dy)
        current_row, current_col = row - dx, col - dy
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= dx
            current_col -= dy
            
        # If we have at least 5 stones in a row, we have a win
        if count >= 5:
            return True
            
    return False