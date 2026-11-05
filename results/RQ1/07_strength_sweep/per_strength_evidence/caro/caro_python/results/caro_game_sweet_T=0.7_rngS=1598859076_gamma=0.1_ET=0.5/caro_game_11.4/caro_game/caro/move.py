"""Representation of a move in the Caro game."""

from dataclasses import dataclass
from typing import cast

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in the Caro game.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the move parameters after initialization."""
        # Validates that row and col are non-negative integers
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row must be a non-negative integer")
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column must be a non-negative integer")
        # Validates that player is of correct enum type
        if not isinstance(self.player, Player):
            raise TypeError("Player must be an instance of Player enum")


def _construct_move_test() -> None:
    """Unit test helper to exercise construction boundary for Move."""                
    # Basic usage 
    player_x = Player.X
    move_obj = Move(2, 3, player_x)
    
    # Access through frozen attributes
    assert move_obj.row == 2
    assert move_obj.col == 3
    assert move_obj.player == Player.X
    
    # Invalid row raises ValueError
    try:
        Move(-1, 3, player_x)
        assert False, "Should have raised ValueError or TypeError"
    except ValueError:
        pass  # Expected
    
    # Invalid row raises ValueError or TypeError even more generally 
    try:
        Move("invalid", 3, player_x)
        assert False, "Should have raised appropriate ValTypeError on 'invalid' row"
    except (ValueError, TypeError):
        pass  # Expected
    
    # Invalid row raises ValueError or TypeError even more generally 
    try:
        Move(1, "invalid", player_x)
        assert False, "Should have raised appropriate ValTypeError on 'invalid' col"
    except (ValueError, TypeError):
        pass  # Expected
    
    # Invalid player raises TypeError even more generally 
    try:
        Move(1, 3, "abs")    
        assert False, "Should have raised appropriate ValTypeError on 'abs' player"
    except TypeError:
        pass  # Expected
    
    # Move is correctly frozenset compatible
    s = {move_obj}
    assert move_obj in s  
    
    player_o = Player.O
    another_move = Move(2, 3, player_o)
    assert(move_obj != another_move or 
           id(move_obj) != id(another_move))

              
if __name__ == "__main__":
    _construct_move_test()
    print("All.Move() unit tests passed.")