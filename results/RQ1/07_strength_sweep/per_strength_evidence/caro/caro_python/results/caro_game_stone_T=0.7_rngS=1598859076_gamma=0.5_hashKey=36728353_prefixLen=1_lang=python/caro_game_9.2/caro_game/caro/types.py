"""Enumerations for Caro game player and status.

These enums define the valid values for the current player and game outcome.
"""

from enum import Enum
from typing import Any


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented by an enum value.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Indicates the current state of the game.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'


def _validate_player_enum(player: Player) -> None:
    """Validate that the provided object is a Player enumeration value.

    Args:
        player: An object to validate as a Player enumeration.

    Raises:
        ValueError: If the object is not a Player enumeration value.
    """
    if not isinstance(player, Player):
        raise ValueError(
            f'Player must be a Player enumeration value, received {type(player)}.')
        
        
def _validate_status_enum(status: Status) -> None:
    """Validate that the provided object is a Status enumeration value.

    Args:
        status: An object to validate as a Status enumeration.

    Raises:
        ValueError: If the object is not a Status enumeration value.
    """
    if not isinstance(status, Status):
        raise ValueError(
            f'Status must be a Status enumeration value, received {type(status)}')
        
# Ensure backward compatibility with older code that might directly use these types
__all__ = ['Player', 'Status']