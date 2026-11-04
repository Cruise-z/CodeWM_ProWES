"""
Pure rule implementation for the Caro game.

This module contains the rule logic for determining if a player has won
the game by placing five or more stones in a row in any of the four
principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function evaluates whether the most recent move at (row, col) results
    in a win condition by checking all four principal directions:
    horizontal, vertical, and the two diagonals.

    Args:
        board: The game board to evaluate.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the move resulted in five or more consecutive stones in
        any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    ]

    # For each direction, count consecutive stones including the newest one
    for delta_row, delta_col in directions:
        # Count in the forward direction
        count = 1  # Include the newest stone
        current_row, current_col = row + delta_row, col + delta_col
        
        # Walk forward in the direction
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Count in the opposite direction
        current_row, current_col = row - delta_row, col - delta_col
        
        # Walk backwards in the direction
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # If we found five or more stones in a row, return True
        if count >= 5:
            return True

    return False