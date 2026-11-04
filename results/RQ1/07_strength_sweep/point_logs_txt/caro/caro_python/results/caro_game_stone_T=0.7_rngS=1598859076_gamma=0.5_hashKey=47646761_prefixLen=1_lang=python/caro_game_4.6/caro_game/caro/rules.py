"""Pure rules implementation for the Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(
    board: "Board", row: int, col: int, player: "Player"
) -> bool:
    """Check if placing a stone creates five or more contiguous stones in any direction.

    This function evaluates all four principal directions from the specified position:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).
    It counts the number of contiguous stones including the newly placed one.

    Args:
        board: The game board to evaluate.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone is being placed.

    Returns:
        True if there are five or more contiguous stones of the same player
        in any direction, False otherwise.

    Note:
        This function assumes the board is large enough and the position is valid.
        It only checks for contiguous lines and does not perform any validation.
        All reads are done via board.get_cell() and board.in_bounds().
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count contiguous stones including the new one
    for dr, dc in directions:
        count = 1  # Count the new stone itself
        
        # Count in the forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False