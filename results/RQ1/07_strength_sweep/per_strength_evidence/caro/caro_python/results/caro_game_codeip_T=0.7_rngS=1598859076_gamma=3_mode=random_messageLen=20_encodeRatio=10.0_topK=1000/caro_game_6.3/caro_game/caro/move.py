"""Immutable data class representing a move in the Caro game."""
from typing import Final
from .types import Player


@staticmethod
def _validate_player(player: Player) -> None:
    """Validates that the player is a valid enum value.
    
    Args:
        player: The player to validate
        
    Raises:
        ValueError: If the player is not a valid enum value
    """
    try:
        Player(player)
    except ValueError:
        raise ValueError(f"Invalid player: {player}")


class Move:
    """An immutable record of a move in the Caro game.
    
    A move consists of a position (row, column) on the board and the 
    player who made the move.
    
    Attributes:
        row: The row index of the move.
        col: The column index of the move.
        player: The player who made this move.
    """
    
    def __init__(self, row: int, col: int, player: Player) -> None:
        """Initialize a move with row, column, and player.
        
        Args:
            row: The row index where the move is played.
            col: The column index where the move is played.
            player: The player who made this move.
            
        Raises:
            ValueError: If the player is invalid or coordinates are negative.
        """
        # Validate player
        _validate_player(player)
        
        # Validate coordinates are non-negative integers
        if not isinstance(row, int) or row < 0:
            raise ValueError("Row must be a non-negative integer")
        if not isinstance(col, int) or col < 0:
            raise ValueError("Col must be a non-negative integer")
            
        self._row: Final[int] = row
        self._col: Final[int] = col
        self._player: Final[Player] = player
        
    @property
    def row(self) -> int:
        """Return the row index of the move."""
        return self._row

    @property
    def col(self) -> int:
        """Return the column index of the move."""
        return self._col

    @property
    def player(self) -> Player:
        """Return the player who made this move."""
        return self._player
        
    def __repr__(self) -> str:
        """Return a string representation of the move."""
        return f"Move(row={self._row}, col={self._col}, player={self._player})"

    def __eq__(self, other) -> bool:
        """Check equality between two moves based on their attributes."""
        if not isinstance(other, Move):
            return False
        return (self._row == other._row 
                and self._col == other._col 
                and self._player == other._player)
        
    def __hash__(self) -> int:
        """Return a hash value for the move."""
        return hash((self._row, self._col, self._player))