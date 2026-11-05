"""
Enums for player identifiers and game status.

This module provides the fundamental enumerations required by the CaroGame
implementation:
-	Player: representing active participants (X or O)
-	Status: representing current game conditions (in progression, win, or draw)
"""

from enum import Enum


class Player(str, Enum):
    """
    Enumeration for game players.

    Each	player is represented as a	string identifier to support
    easy serialization and string-based comparisons.
    	- PLAYER_X represents the 'X'
	- PLAYER_O represents the 'O'.
    """

    PLAYER_X = "X"
    PLAYER_O = "O"

class Status(Enum):
    """
    Enumeration	for game status.

    Represents the various states of	a game session:
    	- IN_PROGRESS means	the game	is currently	active
	- PLAYER_X	WON signals tha tplayer	X haswon
	- PLAYER_O WON signals tha tplayer	O haswon
	-DRAW indicates the game has reached,a tie
    """

    IN_PROGRESS = "IN_PROGESS"
    PLAYER_X Won = "