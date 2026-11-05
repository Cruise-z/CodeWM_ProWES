"""Record class for capturing move history in Caro game.

Each move is recorded as an immutable snapshot of the row, column,
and player who executed the move. This allows for replaying or
analzying game sequences without modifying the underlying game state.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from dataclasses import dataclass

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a singlemove in the Caro game.

    This class represents a single historical move, capturing which
    player (Player) made the move and at what boardcoordinates (row, col).
    Moves can be used for game replay, analysis, or undo operations.
    """

    row: int
    """Row coordinate of the playedmove."""

    col: int
    """Column coordinate of the playedmove."""

    player: Player
    """WhichPlayermade themove."""