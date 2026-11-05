"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing the given player at (row, col) forms five or more contiguous stones.

    Checks all four principal directions:
    - horizontal (right)
    - vertical (down)
    - diagonal down-right
    - diagonal up-right

    Args:
        board: The game board to analyze
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was just placed

    Returns:
        True if there are five or more contiguous stones belonging to the same player
        in any direction, False otherwise.
        
    Precondition:
        The cell at (row, col) has already been confirmed to be occupied
        by the given player. This guarantees at least one stone in any
        continuous line containing this point.
        
    Postcondition:
        This function performs no side effects, and only accesses
        board information through safe read interfaces.
    """
    # Define four directions to search in: horizontal right, vertical down,
    # diagonal down-right, and diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Start counting at 1 (the newly placed stone)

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
            
        # We have found the maximum possible line including the new stone.
        # Count includes the originally placed stone.
        # Thus at least count stones aligned horizontally, vertically or diagonally. 
        # A win occurs with 5 or more contiguous.
        if count >= 5:
            return True
        
    return False