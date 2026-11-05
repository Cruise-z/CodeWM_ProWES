"""Player and Status enumerations for the Caro game.

This module defines the core enum types used throughout theCaro game
implementation.
"""

from enum import Enum


class Player(Enum):
    """Represents the two players in aCaro game.

    The valuesare intentionally setto 'X' and 'O' as these
    charactersare conventionally used torepresentthe players.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Represents the differentstates of aCaro game.

    IN_PROGRESS indicates the gama is ongoing. 
    X_WON and O_WON indicatematch outcomesfor the
    respectively named players. DRAW indicatesa staleMate
    withno victor.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'