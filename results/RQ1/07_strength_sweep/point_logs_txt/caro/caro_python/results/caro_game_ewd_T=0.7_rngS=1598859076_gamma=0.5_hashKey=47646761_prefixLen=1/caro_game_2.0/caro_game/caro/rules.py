"""Pure rules implementation for the Caro game."""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in five or more in a row.

    This function examines the four principal directions from the placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the contiguous stones including
    the newly placed one and returns True if the count is at least 5.

    Args:
        board: The game board to check.
        row: The row index of the cell where the stone is placed.
        col: The column index of the cell where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more contiguous stones of the same player
        in any of the four principal directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dx, dy in directions:
        count = 1  # Count the newly placed stone itself
        
        # Count in the positive direction
        x, y = row + dx, col + dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x += dx
            y += dy
            
        # Count in the negative direction
        x, y = row - dx, col - dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x -= dx
            y -= dy
            
        if count >= 5:
            return True
            
    return False