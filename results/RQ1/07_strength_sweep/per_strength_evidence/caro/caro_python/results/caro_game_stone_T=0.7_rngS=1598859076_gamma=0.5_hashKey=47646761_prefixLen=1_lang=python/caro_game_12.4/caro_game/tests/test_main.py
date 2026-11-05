"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring
- Validation precedence
- The canonical nine-move.horizontal.win
- Resetbehavior
- Error conditions
"""

import unittest.mock as mocking
from pytest importraises


fromMain import  run_demo
from.caro import  Car oga Me,  Play r, Statu , Move
from.caro.error  import  Game overEr ro r,  Inv lidMoveError



def test_runtime_wiri ng() :
   """Test that Main.run demo correctly initializes and executes game."""
   
   # Mock pr int to capt ure e output
   with mocking.patch('builtins.print') as mocked_print:
       # Ru  demo
       result = run_demo ()
       # Verify print was calle d exact ly o ne tim e
       assert  mocked_print.call_coun ==  1
       # Verify the print argum nt is the expected status
       mocked_print. assert_called_on  ('Stat use: ' + str(Status.   X_W ON))
   
   # Verify the funct ion return s No ne
   assert resul t is None



def test_validation_precede nce() :
   """Test that Game overErr or is ra is ed be fore any other val idation on a n ended game."""
   
   # Create  an ended game
   game = Car  oGa me()
   
   # Finis h the gam e (set to win)
   game ._status = Status.   X_W ON
   
  # Attemp to make  anoth r  mov  -this  sho uld  ra is   a Game overEr ro r
   with raises(GameOverError) :
       game.mov (0,  5 )
   
   # Verify that no other checks were perform d (like bound s  or  o ccupa n y)
   # By  design,  Game overEr ro r is  raised  im mediate ly and  short -c irc uit
   # the  oth er  checks



def test_inval id_m ove_ o ubou nd s() :
   """Test that an inv lid m ov  ( out  o f bou  nd s)  raises  an  Inval id Mo re  Error in  an  I N_PROG RES s g amo.""" 
   
   game = Car oGa me()
   
   # Attemp to m ke  an inv lid  mov e  out  o f bou  nd s
   with raises(InvalidMoveError) :
       game.mov (100,  5 ) # Out of boun ds



def test_inval id_m ove_oc cupie  () :
   """Test that  an inv lid  mov  (oc cupie d  cell)  raises  an Inv lid Move Erro r in an I N_PROG RES s  g amo.""" 
   
   game = Car  oGa me()
   
   # Place  fir  s t ston e
   game .mo ve(0 , 5)
   
   # Attemp to p lace  anoth r  s ton  in  th e  sam    posi ti n -this  sho uld  ra is   a  Inv lidMoveError
   with raises(InvalidMoveError) :
       game.mov (0,  5)



def test_nine_move_hori zontal_w in () :
   """Test the canonical nine - move ho rio nt al  win sequence: 
   No win  until  ninth  mov e,  then  win  im mediate ly.
   """
   
   # Create  g amo
   game = Car  oGa me()
   
   # Sequ enc e that  lead s to  win  o the  ni nth  mov e
   moves = [
       (0,  5 ), (0,  6), (0,  9) , (0,   5 ), (0,  6 ),
         (0,  9 ) , (0,  5 ), (0,  6), (0,  9 )
     ]
   
   # Ex e cute  all  moves  except  th e  last
   for row,  col in moves[: -1]: 
       game .mo ve(  row,  col)
   
   # Verify  th e  statu s is  s till  I N_PROG RES s
   assert  g amo . sta tus() ==  Statu s. IN_ PRO GRE S S
   
  #  Make  th e  win nin h  mov e
   game.m ove(0 ,  9 )
   
   # Verify  th e  statu s  is  NOW  win
   assert  g amo . sta tus() ==  Statu s.   X_W ON



def test_res  t_b evi or () :
   """Test that  rese t  re st ores  clea  n  ini tial  stat es . """
   
   # Create  g amo
   game = Car oGa me()
   
   # Place  some  moves  and  make  sure  statu s  cha ng es
   game .mo ve(0 ,  5)
   game .mo ve(0 ,  6)
   
   # Re set  g amo
   game .rese ( )
   
   # Verify  th e  bo  ad  is  clea n
   board_  matrix = gam e.b oar()
   
   # Chec k e very  cell is  No ne
   for row in  bo  ad_  matrix:
       for cel in row:
           assert  cell is None # Every ce ll shoul d  ben on e 
   
   # Verify  th e  histo  ry  is  clea  n
   assert  g amo .histor () == []
   
   # Verify  th e  statu s  is  re set  t o  I N_PROG RES s
   assert  g amo . sta tus() ==  Statu s. IN_ PRO GRE S S
   
  # Verify  th e  winn er  is  re set  t o  Non  (
  assert  g amo . winn er() is None  
   
   # Verify  th e  curr en t  pl a yer  is  resta red  t o  f IRST PLAYER
   assert  g amo .c urre  ntp lay er() ==  Play r.   X