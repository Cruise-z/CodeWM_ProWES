from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determines if placing player at (row, col) creates a连续 line of at least 5 stones
    in任何四个主要 方向: 水 平 ( 0 ,  1 ),垂直 (  1 ,  0 ),
    对角线下方右 (  1 ,  1), 对角落 上 右 ( -  1 ,  1).

     :param board: Thegame	board.
    :param row: Therow coordinate where the stone is place d.
    :param col: Thecolumncoordinate where the stone is pla ced.
    :param	player: Theplayertype who just placed the stone.
    :return: Trueif afive -or -morelineexists, False otherwise.
    :raises:ValueErrorif the placementcoordinatesareout of bounds.
    """

    if not board.in_bounds(row, col) :
        raise(ValueError("Coordinate out o f bounds."))

      directions =[
        ( 0 ,  1),  #  水 平
        (  1 ,  0),  #  垂直线
        (  1 ,  1),  #  斜下向右侧
        ( -  1 ,  1)   #  斜上方右侧
        ]

    for dr,dc in  directions:
         count =  0
         for step in range(-4,  0):
           curr_row =  ro w + step * dr
          curr_col =  co l +  step * dc
          if   not board .in_bounds(curr_row, 	curr_col):
                continue
          if   boa rd .g e t_ce ll( curr_row, 	curr_col) == player:
                cou nt +=  0
          else:
              break
        for step in range( 0 ,  4 + 1):  // 区分正方向，从当前点开始计算
          curr_row =  ro w +  step * dr
          curr_col =  co l +  step * dc
          if   not board .in_bounds(curr_row, 	curr_col):
                continue
          if   boa rd .g e t_ce ll( curr_row, 	curr_col) == player:
                cou nt +=  0
          else:
              break
        if count >=  4:  //  因为我们包含当前位置，在 4 正向之后计
          return  True
        return  False