"""Pure rule implementations for the Caro game.

This module implements the core winning condition logic without side effects.
The primary exported function checks for five consecutive same-color stones
along any of the four cardinal/directional lines from a specified position.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This is a pure function checking all four directional lines from the
    most recently played position (row, col) to detect if any have 5 or more 
    contiguous stones belonging to the current player.

    Args:
        board (Board): The current board state
        row (int): The row index where the stone was placed
        col (int): The column index where the stone was placed
        player (Player): The player placing the stone

    Returns:
        bool: True if a win condition is met, otherwise False
    """

    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dr, dc in directions:
        count = 1  # Start counting with current stone
        
        # Check positive direction (from stone outward)
        r, c = row + dr, col + dc
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += dr
            c += dc
            
        # Check negative direction (from stone outward)
        r, c = row - dr, col - dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r -= dr
            c -= dc
            
        # Win condition is met if count >= 5
        if count >= 5:
            return True
    
    return False