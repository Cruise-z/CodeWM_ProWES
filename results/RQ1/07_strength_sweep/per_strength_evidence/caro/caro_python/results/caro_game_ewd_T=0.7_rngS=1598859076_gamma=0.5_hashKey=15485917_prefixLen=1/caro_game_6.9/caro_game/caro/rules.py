"""Pure rule implementations for the Caro game.

This module implements the core winning condition logic,
determining whether a player has five or more stones in a
line after placing one stone on the board.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more.

    This function examines the four principal directions from the newly placed
    stone: horizontal, vertical, diagonal-down-right, and diagonal-up-right.
    It counts the total number of consecutive stones (including the newly placed
    one) that form a straight line. If the count is 5 or more, the function 
    returns True, indicating a win condition.

    Args:
        board: The board instance representing the current game state.
        row: The zero-based row index where the stone was placed.
        col: The zero-based column index where the stone was placed.
        player: The player ('X' or 'O') who just placed the stone at (row, col).

    Returns:
        bool: True if a straight line of five or more stones is formed;
              False otherwise.

    Note:
        The function does not mutate the board and makes no assumptions
        beyond what's explicitly provided. It relies solely on the 
        Board methods for accessing the state.
    """
    
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]
    
    # Check each direction for a potential winning line
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check positive direction (from the placed stone outward)
        r, c = row + dr, col + dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r += dr
            c += dc
            
        # Check negative direction (from the placed stone backward)
        r, c = row - dr, col - dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r -= dr
            c -= dc
            
        # Early termination check
        if count >= 5:
            return True
    
    return False