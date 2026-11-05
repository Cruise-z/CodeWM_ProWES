"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms five or more contiguous stones.

    Checks all four principal directions:
    - horizontal (left/right)
    - vertical (up/down)
    - diagonal down-right
    - diagonal up-right

    The function considers the newly placed stone as the center and counts
    outward along each direction, ensuring that at least five stones (including
    the placed one) lie consecutively in the same line.

    This function is pure -- it reads the board via get_cell/in_bounds methods
    and makes no side effects.

    Args:
        board: Reference to the game board object.
        row: Row index of the newly placed stone.
        col: Column index of the newly placed stone.
        player: Player who placed the stone.

    Returns:
        True if placing the stone forms five (or more) contiguous stones,
        False otherwise.
    """
    # Define four directions to search:
    # horizontal right (0,1)
    # vertical down (1,0)
    # diagonal down-right (1,1)
    # diagonal up-right (-1,1)
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Count includes the placed stone

        # Search forward along the direction (dx, dy)
        x_forward, y_forward = row + dx, col + dy
        while (
            board.in_bounds(x_forward, y_forward)
            and board.get_cell(x_forward, y_forward) == player
        ):
            count += 1
            x_forward += dx
            y_forward += dy
            
        # Search backward along the opposite direction (-dx, -dy) 
        x_back, y_back = row - dx, col - dy
        while (
            board.in_bounds(x_back, y_back)
            and board.get_cell(x_back, y_back) == player
        ):
            count += 1
            x_back -= dx
            y_back -= dy
            
        # Early termination: found 5 or more contiguous?
        if count >= 5:
            return True
        
    return False