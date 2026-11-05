"""Pure rules for Caro game win detection.

This module contains the implementation of the win detection logic for the Caro game.
It provides a function to determine if a move creates a winning condition by forming
five or more stones in a row in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, and diagonal up-right) from the newly placed stone to
    see if it forms a continuous line of five or more stones of the same player.

    Args:
        board: The game board instance
        row: The row coordinate where the stone was placed
        col: The column coordinate where the stone was placed
        player: The player who placed the stone

    Returns:
        True if the move creates a line of five or more stones, False otherwise

    Note:
        This function assumes that the placement at (row, col) is valid and
        that the cell is already occupied by the player. The function only
        checks the surrounding positions and does not modify the board state.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
    
    return False