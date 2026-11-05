"""Pure rules implementation for the Caro game.

This module contains pure functional logic for determining game-winning
conditions based on board state and recent move.
"""

from typing import Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning sequence.

    A win occurs when there are five or more stones of the same color
    in a row, either horizontally, vertically, or diagonally.

    Args:
        board: Current game board instance.
        row: Row index of the most recently placed stone.
        col: Column index of the most recently placed stone.
        player: Player whose stones we're checking for a winning sequence.

    Returns:
        True if a sequence of five or more stones exists in any of the
        principal directions, False otherwise.
    """
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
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