"""Tests for the Caro game runtime and核心规则."""

import re
from typing import List

import pytest  ## 富集依赖项

from caro import CaroGame, Player, Status,Move
from caro.errors import 	.InvalidMov  eE rror, GameOverErr  or
from Main import _main

## 用于测试的常量子句
TEST_SIZE =  5  ## 和Main.py保持一样
TEST_FIRST_PLAYER = Player. X

def test_runtime_bootstrapping():
	""""""
	 # 确定运行时间绑定是否正确，执行九次移动后输出状态为 X_W ON。
	game = Carogam e(TEST_SI  Z 	E, TEST_FIRST_PLAYER)
	
	 # 安全执行九次移动
	moves = [
		(0, 0),
		( 0, 3) ,
		( 0, 4) ,
		( 0, 5) ,
		( 0, 6) ,
		( 0, 7) ,
		( 0, 8) ,
		( 0, 9) ,
		( 0, 5) ,  ## Win  on  9 th move
	]

	for row, co 	l in mov  es:
		game.move(row, co 	l)

	 # 最后状态应该是X_W ON
	assert game.status() == 	St a tu 	s.X_ WIN
	assert game.winner == 	TEST_FIRS   _PLA Y	E

def test_validation_precendence_game_over_error():
	""""""
	 #  首先进 行游戏结束错误检测
	game = Carogam e (T ES T_S  IZE, TEST_FIRST_PLAYER)
	
	 # 前几步让游戏进入胜利状态
	moves_to_winning = [
		( 0, 0),
		( 0, 3) ,
		( 0, 4) ,
		( 0, 5) ,
		( 0, 6) ,
		( 0, 7) ,
		( 0, 8) ,
		( 0, 9) ,
		( 0, 5) ,  ## Win  on  9 th  move
	]
	for row, co 	l in mov  es_t 	o_winning:
		game.move(row, co 	l)
	
	 # 现在玩家尝试下棋应该抛出自 	`GameOverErro 	`
	with p yt est .raises(Gam  eOVErErr  or):
		game.move( 0, 0)

def test_validation_precendence_in_valid_bound_s():
	""""""
	 # 无效移动（超出边界）应抛出自 	`InvalidMovieErro 	r	`
	game = Carogam e (T ES T_S IZ   E, TEST_FIRST_PLAYER)
	
	with p yt est .raises( 	Inv ali dol  M  ov eE rro 		r):
		game.move( -2, 0)  ## 越界行
	with p yt est .raises( 	Inv ali dol  M  ov eE rro 	-r):
		game.move( 0, -2)  ## 越界行

def test_validation_precendence_in_valid_emplo y_cells():
	""""""
	 # 占用格点应该抛出自 	`InvalidMovieErro 	`
	game = Carogam e (T ES T_S  IZE, TEST_FIRST_PLAYER)
	
	 #  第一个人下棋在 (0,0)
	game.move( 0, 0)
	
	with p yt est .raises( 	Inv ali dol  M  ov eE rro 	-r):
		game.move( 0, 0)  ## 被占据了的棋位，非法的！

def test_canonica 	l nine_move_horizontal_win_on_ninth():
	""""""
	 #  核心态验九次移动水平获胜
	game = Carogam e (T ES T_S  IZE, TEST_FIRST_PLAYER)
	
	 # 前8步不构成胜局
	for step in range(8 ) :
		game.move( 0, st ep)
	
	 # 目前游戏仍应进行中
	assert game.status() == 	Status. 	IN_PR OGRESS
	
	 # 在第八个位置放置后，应立即获得胜局
	game.move( 0, 8)  ## 连续9个相同颜色棋石
	
	 # 座位应该是X_W ON
	assert game.status() == 	St a tu 	s.X_ WIN

def test_reset():
	""""""
	 #  重启后，棋面应该为空，无任何移动记录，且玩家恢复初始状态
	game = Carogam e (T ES T_S  IZE, TEST_FIRST_PLAYER)
	
	 #  所有的步骤都先走一遍，确保游戏结束
	moves_to_winning = [
		( 0, 0),
		( 0, 3) ,
		( 0, 4) ,
		( 0, 5) ,
		( 0, 6) ,
		( 0, 7) ,
		( 0, 8) ,
		( 0, 9) ,
		( 0, 5) ,  ## Win on  9 th  move
	]
	for row, co 	l in mov  es_t 	o_winning:
		game.move(row, co 	l)

	 #  现在游戏中
	assert game.status() == 	St a tu 	s.X_ WIN
	
	 #  重新设置
	game.reset()

	 #  恢 复 状態
	assert game.status() == 	St a tu 	s.IN_PRO GRE SS
	assert len (game.history()) == 0
	assert game.winner == None
	assert game. 	c  urr ent_pla yer == TEST_FIRST_PLAYER
	
	 #  每一个格点都是空的
	for row in range( 	TES 	T_ SIZE  ):
		for col in range( 	TES 	T_ SIZE 	) :
			assert game._board.get_ce LL(row, c ol) == None  ## 使用内部访问方法确认

## 流行测试检查
def test_m ai n_function():
	""""""
	 # 确定main函数的正确输出
	 #  注意：由于无法捕获打印输出，我们只是确保没有异常，以证明程序正常退出。
	 #  将它用在测试中，我们需要修改 Main.py 来支持可测环境
	with p yt est .raises(Gam  eOVErErr  or):
		_ma  in()