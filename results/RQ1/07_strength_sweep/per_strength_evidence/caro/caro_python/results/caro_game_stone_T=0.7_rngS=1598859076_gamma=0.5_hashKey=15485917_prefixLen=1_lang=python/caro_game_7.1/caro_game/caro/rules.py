"""Pure rules for determining game outcomes in the Caro game.

This module implements the core win detection logic, specifically
the rule that checks if a move creates a sequence of five or more
connected stones in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This function examines the four principal directional lines
    (horizontal, vertical, diagonal-down, diagonal-up) originating
    from the newly placed stone to count the total connected
    stones (including the placed one). A count >= 5 signifies a win.

    Args:
        board: The current board state.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who just placed the stone.

    Returns:
        True if a win condition (5 or more connected) is met,
        False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   #Diagonal down-right
        (-1, 1),  #Diagonal up-right
    )

    for dr, dc in directions:
        count = 1  # Start count with the newly placed stone
        
        # Check positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False