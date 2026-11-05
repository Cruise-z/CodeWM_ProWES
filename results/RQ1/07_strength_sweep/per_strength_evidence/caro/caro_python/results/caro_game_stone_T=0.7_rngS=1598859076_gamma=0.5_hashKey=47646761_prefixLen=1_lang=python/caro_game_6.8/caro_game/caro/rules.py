"""
Pure rule definitions for the Caro (Gomoku) game.

This module contains the logic for detecting wins in the Caro game,
specifically the `has_five_or_more` function that checks if a player
has five or more stones in a continuous line in any of the four
principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: "Board",
    row: int,
    col: int,
    player: "Player"
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    This function checks all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the
    given cell to count how many consecutive stones belonging to 
    the specified player exist, including the new stone being placed.

    A win condition is met when there are five or more such stones
    in a continuous straight line.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if the new stone creates a continuous line of at least
        five stones belonging to the player; False otherwise.

    Examples:
        >>> board = Board(15)
        >>> board.set_cell(0, 0, Player.X)
        >>> board.set_cell(0, 1, Player.X)
        >>> board.set_cell(0, 2, Player.X)
        >>> board.set_cell(0, 3, Player.X)
        >>> board.set_cell(0, 4, Player.X)
        >>> has_five_or_more(board, 0, 4, Player.X)
        True
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) for Horizontal, Vertical, Diagonal Down-Right, Diagonal Up-Right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones going forward from (row, col) in the current direction
        count_forward = 1  # Start counting with the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_forward += 1
            r += dr
            c += dc
            
        # Count stones going backward from (row, col) in the inverse direction
        count_backward = 0
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_backward += 1
            r -= dr
            c -= dc
            
        # Total count is forward + backward + 1 (the new stone)
        total_count = count_forward + count_backward
        
        # If we found at least 5 stones in a continuous straight line
        if total_count >= 5:
            return True
            
    # If no direction has 5 or more stones
    return False