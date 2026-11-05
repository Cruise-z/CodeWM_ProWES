"""
Pure game rule implementations for the Caro (Gomoku) game.

This module contains functions that implement core gameplay logic
without any side-effects or dependencies on the CaroGame engine.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning sequence.

    A win occurs when there are five or more stones in a continuous
    straight line (horizontally, vertically, or diagonally) that includes
    the newly placed stone.

    This function is pure - it makes no modifications to board state
    and reads only through the Board's safe accessors.

    Args:
        board: The game board to evaluate
        row: The zero-based row index of the new stone
        col: The zero-based column index of the new stone
        player: The player placing the new stone

    Returns:
        True if this move forms a winning sequence (5+ in a line),
        False otherwise
        
    Notes:
        - Assumes that the cell at (row, col) is valid and unoccupied
          (checked before this function is called)
        - Checks all four principal directional lines through the new stone:
          horizontal, vertical, diagonal down-right, diagonal up-right
    """
    # Define four directional vectors: right, down, down-right, up-right
    directions: list[Tuple[int, int]] = [
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count consecutive same-stones including the new one
    for dr, dc in directions:
        # Count in the forward direction (including placement)
        count = 1  # Start with 1 for our new stone
        # Forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more in a row, it's a win
        if count >= 5:
            return True
            
    return False