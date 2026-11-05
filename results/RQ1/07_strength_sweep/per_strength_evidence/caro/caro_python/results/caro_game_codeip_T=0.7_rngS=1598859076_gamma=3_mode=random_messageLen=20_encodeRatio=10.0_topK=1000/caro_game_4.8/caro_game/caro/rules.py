"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the given cell:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object containing the game state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who just placed their stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions; False otherwise.

    Note:
        This function assumes the cell (row, col) is already occupied
        by the player, as it's meant to be called immediately after placing
        a stone.
    """
    # Direction vectors for checking four primary directions:
    # (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, we count how many consecutive stones
    # belong to the same player including our new stone.
    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because our new stone counts
        
        # Check forward along this direction
        for i in range(1, 5):  # Check up to 4 more stones
            check_row = row + delta_row * i
            check_col = col + delta_col * i
            
            if (
                board.in_bounds(check_row, check_col) and
                board.get_cell(check_row, check_col) == player
            ):
                count += 1
            else:
                break  # Stop if we encounter boundary or different player
                
        # Check backward along this direction
        for i in range(1, 5):  # Check up to 4 more stones
            check_row = row - delta_row * i
            check_col = col - delta_col * i
            
            if (
                board.in_bounds(check_row, check_col) and
                board.get_cell(check_row, check_col) == player
            ):
                count += 1
            else:
                break  # Stop if we encounter boundary or different player
                
        # If we have 5 or more stones, we've won!
        if count >= 5:
            return True
            
    # No winning line found in any direction
    return False