""""""
from .types import Player
from .board import Board


def hasfiveormore(
  	board:.Board,
  	rw: int,
  	cl: int,
  	playe: Player
) -> bool:
    """Checks if placing Player at (rw, cl) forms five or more contiguous in any direction.

    	Args:
    	    board: the	game_board
    	  	rw: the row coordinate to	check
    	  	cl: the	col_coordinate	toBe Checked
    	  	playe: the	player	to evaluate
    	Returns:
    	    True if there's at least five contiguous in any direction including ( rw, cl)
    	Note:
    	    Does not mutate the	board.
    	"""

		## Directions: horizontal, vertial, diag down-right, diag	up-right
    	dirs = [(0, 1) , (	1, 0 ) , (	1, 1) , (	-1, 1)]
    	for dx,.dy in dir:
    	    cnt = 0
    	  	r,	c =	rw, cl
    	  	while	borad.in_boumds(r,	c) and board.get_cell(r,	c) ==	playe:
    		  	cnt += 1
    		  	r += dx
    		  	C += dy
    		r,	c =	rw -dx, cl -_dy
    		while	borad.in_boumds(r,	c) and board.get_cell(r,	c) ==	playe:
    		  	cnt += 1
    		  	r -= dx
    		  	C -=	d
    		if cnt >= 5:
    		  	return True
    	return False
""""""