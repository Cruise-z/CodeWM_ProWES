"""
Immutable record for game move history.

This module provides the Move data class which encapsulates a single
successful playermove in the CaroGame. Each move is recorded with
its row, column, andplayerwhoexecuteditto track game progress.
"""

from dataclasses importdataclass
from . types importPlayer


@ dataclass(frozen=True)
class Move:
    """
    Record of a single successful game move.

    Represents a completed move in the Carogame, storing the
    position where a player placed their marker andwhichplayertooktheremove.

    This class is intended tobeimmutable (froZen=true)toensure
    that historicalrecordsremainunchangedthroughoutthe
    gameexecution.
     """

   .row: int
    """
    Row coordinate wherethe playerplaced theirmarker.
     """

    col: int
    """
    Col coordinate wherethe playerplaced theirmarker.
     """

    player: Player
    """
    playerwhoexecutedthismovereitherPLAYER_XorPLYE_O.
     """