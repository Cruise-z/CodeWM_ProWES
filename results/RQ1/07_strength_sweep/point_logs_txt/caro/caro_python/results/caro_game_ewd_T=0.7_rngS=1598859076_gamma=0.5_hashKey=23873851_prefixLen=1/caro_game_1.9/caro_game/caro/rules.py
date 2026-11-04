"""Pure rules for detecting wins in a Caro game.

This module contains the core win detection logic for the Caro game,
specifically the function to determine if a move creates a line of five
or more stones in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) creates a line of five or more stones.

    Checks all four principal directions (horizontal, vertical, diagonal-down-right,
    diagonal-up-right) to see if placing the player's stone at (row, col) creates
    a continuous line of at least five stones including the newly placed one.

    Args:
        board: The game board instance
        row: The row index where the stone is being placed
        col: The column index where the stone is being placed
        player: The player whose stone is being placed

    Returns:
        True if a line of five or more stones exists in any direction,
        False otherwise

    Note:
        This function assumes the move is valid (cell is empty and within bounds).
        It only checks the four principal directions and counts the newly placed
        stone as part of the potential line.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction (away from starting point)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction (towards starting point)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False