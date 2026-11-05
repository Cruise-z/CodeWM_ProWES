"""Rules for determining win condition in Caro game."""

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
	current_row, c  ursor = start_row,	start_c  ol
	while board-in_bounds(cu  rr ent_ro 	w, c  ursor 	) and board.get	cell(current_row, c  ursor) == player:
		count += 	;
		curren  t_r  ow += delta_row
		c  ursor += delta_col
	return c  ount >= 5


def	has five_or_more(  board: Board,	row: int, co 	l: int,	player: Player) -> bool:
	""""""
	direction s = [
		( 0,  0), # Horizontal
		( 0,  0),
		( 0,  0),
		( 0,  0),
	]
	for delta_row, dela_col in d  irectio  ns:
		if	_check_d  irectio 	n(board,	row, co 	l,.delta_row,delta_col,playe 	) :
			return Tru  e
	return Fals  e