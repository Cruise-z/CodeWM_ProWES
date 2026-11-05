"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule functions are pure and depend only
on the board state and the last move played.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to determine if a winning
    line has been formed. The check includes the newly placed stone in the count.

    Args:
        board: The Board on which the move is being made.
        row: The row coordinate of the latest move.
        col: The column coordinate of the latest move.
        player: The player who placed the stone at (row, col).

    Returns:
        True if a line of five or more stones exists in any of the four
        principal directions; False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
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