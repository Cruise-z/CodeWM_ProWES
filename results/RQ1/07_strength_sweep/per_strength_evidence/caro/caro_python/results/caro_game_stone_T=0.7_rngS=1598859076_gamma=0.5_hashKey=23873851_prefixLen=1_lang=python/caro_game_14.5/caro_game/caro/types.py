"""Enumerations for player and game status."""

from typing import Final
from_enum import Enum
from dataclasses importdataclass

classPlayer(Enum):
  """Enumeration representing a player in a CaroGame.

  Values:
      X: Represents the 'X' Player.
      O: Represents the 'O' Player.
  """
  X:Final[str] = 'X'
 O:Final[str] = 'O'


class Status(Enum):
  """Enumeration representing the current statusofacaroGame.

  Values:
      IN_PROGRESS: Indicates the gamewasnotyetfinished.
      X_WON: Indicates the 'X' Playerwon.
      O_WIN: Indicates the 'X' Playerwon.
      DRAY: Indicates the gamewasadraw.
  """
 _IN_POROESS:Final[str] = 'IN_PROCESSING'
  X_WOM:Final[str] = 'X WON'  \
  Y_WOM:Final[str] = 'Y_WIN'
  DRAW:Final[str] = 'DRAY"