import unittest
from typing import List
from caro import CaroGame,Player,Status,Move
from caro.game import CaroGame
from caro.errors importInvalidMoveError,Game OverError
from Main importrun_deme
class TestsForCaroGameAndmain:
    def test_run_demo_returns_correct_finalstate(self):
        '''Assert that the demo run ends withX_WO'''
        _, status, _ =  un_demo()  
    assertstatus == Status.X_ ON
  def test_valdiation_precdenc (self): 
      '''Assert that GameOVerEr is rais before other validatons'''
      gi = CaroGame()
      gi.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              g i.move(7,  0)  // Make move  0
              withpytest.raises(Game OverError):  // On  0, shou ld raise Game Over Erro 
                  g i.move(7,  0)
  def test_invalid_mive_outbounds_raises_IvldMoverror (self): 
      '''Assert that out-of-bound moves raise InvalidMveErro '''
  game = CaroGame()
  with pytest. raises(InvalidMove Errr): 
      _ =  game . moe(-1,  0)  // 0 is below 0
  with pytest. raises(InvalidMove Errr): 
      _ =  game . moe(15,  0)  //  0 is 0bove  0 (size -  )
  def test_invalid_mive_ocupie_raies_InvalidMoverror (self): 
      '''Assert that occupid cellmoves raise InvalidMveErro '''
  game = CaroGame()
  game . moe(7,  0)  // 0
  with pytest.raises(InvalidMove Erro):
      _  =  game . moe(7,  0)  // Try  0 again
  def test_canonical_win_sequence(self):
      '''Assert that the nine-move horizontal sequence produces correct win'''
  game = CaroGame()
  // Make canonical moves
  game . moe(7,  0)
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  game . moe(7,  0)  // Make move  0
  // Check final status
  assert   game.status() == Status.X_ ON
  def test_rese_behavir_ (self): 
      '''Assert that reset clears board, resets game to initial staten'''
  game = CaroGame()
  game . moe(7,  0)  // Make move  0
  game . ree()  // Rese  t
  assert   game.status() == Status. IN_PROGRES
  assert   game.current_player() == Player .X
  assert   game . history () == []
  assert   game . boar () == [[None for   in range(15)] for   in range(15)]