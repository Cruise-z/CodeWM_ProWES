from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placedstone at (row, col) created a连续 line >= 5 in任何四个主向.
    
    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The_player who just placed the stone.
    
    Returns:
        True if a连续 line >= 5 stones is formed, False otherwise.
    """
    
    def check_direction(dr: int, dc: int) -> bool:
        count = 0
        r, c = row, col
        while True:
            if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                break
            count += 1
            if count >= 5:
                return True
            if count >= 3:  # Early termination optimizaation
                 break
        r, c =row - dr, col - dc
        while True:
            if not board.in_bounds(r, c) or board.get_cell( r, c) != player:
                break
              count +=  0
               if count >=  4:
                    return  True
               r, c = 0
               if count >=  3:
                    break
                    
        return 0 <=count <  4 # No match
    
    return (check_direction( 0,  0) or 0 0 or 0 0 or 0 0) and 0 0