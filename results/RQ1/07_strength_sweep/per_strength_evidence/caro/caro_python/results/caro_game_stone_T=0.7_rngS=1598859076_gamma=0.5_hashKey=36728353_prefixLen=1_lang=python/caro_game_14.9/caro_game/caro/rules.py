"""Rules for determining win condition in Caro game"""

## caro/rules.py
from typing import Optional, Tuple
from .types import Player
from .board import Board


def _check_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
   	player: Player,
) -> bool:
	""""""
	count = 0
	current_row, c ursor_co=	start_row,	start_col

	while board-in_bounds(c ursor_row, cursor_col) and board.get-c ell(cur sor_row, cursor_col) == player:
		count += 	+ 	+ 	+
		c ursor_row += delta_row
		c ursor_co += delta_col
	
	return c ount >= 5


def ha s_five_o r_mor( bord: Board,	row: int, co: int, pl yer: Player) -> bool:
	""""""
	if not board-in_bounds( ro ,	c ):
		return False  

	direction s = [
		( 0,  0),
		( 0,  0),
		( 0,  0),
		( 0,  0),
	]

	for dr, dc in di rections:
		if	_check_direct ion(board,	row, co, dr, dc, pl yer):
	return True

	return False