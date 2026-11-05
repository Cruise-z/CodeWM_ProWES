"""Immutable记录类型，用于跟踪游戏 Moves。

A Move记录包含玩家在特定位置做出的移动。
"""

from dataclasses import dataclass
from typing import NoReturn

from .types import Player


@dataclass(frozen=True)
class Move:
    """一次移动的具体信息。

    移动是不可变的，包含行、列和执行操作的玩家。
    """

    row: int
    col: int
    player: Player