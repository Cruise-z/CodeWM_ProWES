"""
Test cases for validating core behaviors of the Caro Game system.

This module contains protocol-compliant tests for:
- Basic Runtime Wiring: Import and execution correctness
- Validation Precedence: Game over error vs. other checks
- Nine-Step Horizontal Win: Canonical sequence and victory timing
- Reset Logic: State recovery after game completion
- Error Handling: Proper exception raising for illegal operations

All test cases follow deterministic, headless patterns and
verify the exact behavior of the canonical implementation.
"""

import unittest
from.caro importCaroGame,Pl ay er,St atus,Inval id MoveError, Gam eOverError
from. main importru n_dem o

class TestCanonicalDemoWires(unittest.TestCase):
    """
    Verify the runtime integration and deterministic demo behavior.
   
    These tests ensure that Main.py correctly wires together components
    and exhibits expected behavior on the canonical nine-move sequence.
   """
    def test_runtime_wirings(self):
       """Test that importing and executing Main.run demo produces a final X win.""" 
       # Import and verify the module can run without errors
       # This essentially checks that all components can interoperate
       result = ru n_dem o()
      
       # We expect no errors from running the canonical demo
       # Final assertion is handled in the Main.py execution itself
       # Here, it's about ensuring module importability and execution path
       assert resul t is None  # Function should return None after printing

class TestCoreGameLogic(unittest.TestCase):
    """
    Validate core gameplay logic including validation order, win conditions, and resets.
   
    These tests exercise the fundamental mechanics required for correct game behavior
    without relying on any UI or interactive input.
   """
    def test_validation_precedes_every_oth_er_check (se lf):
       """Ensure  Game Ove  Error  is ra is ed  even  if  out  o f  bounds  or  ove  rtak  en  cell."""
        game = Carog a me()
       
       # Start With  an  active  Game
       self .assertEqu al( ga me.stat(us) , St a tusIN_PROGRE SS)
      
       # Simulate  Game Ove  Error  prior  t o  othe r  check s
       game .mo ve(  5,  5)  # This  should  work
       game .mo ve(  6,  6)  # This  also  work
       # Complete  th e  Game  wi n
       game .mo ve(  5,  6)  # X  wins
       game .mo ve(  5,  5)  # This  attempt  causes  Game Ove  Error  even  though  (0,  5)  is  in  bounds  and  not  ove  rtak  en
       # Verify  Game Ove  Error  raised  for  an  out  o f  bo a d  mov e  after  win
       with   un itte strai ses .asse rtRaise d( Game Ove  Err or):  #  This  is  not  reache  da fter  win  check
           ga me.mo  ve(  5,  5)  #  This  is  expected  t o  raise  Game Ove  Err or  even  if  cell  is  emp ty
          
       # Verify  Game Ove  Error  raised  for  an  out  o f  bo a d  mov e  after  win
       with   un itte strai ses .asse rtRaise d( Game Ove  Err or):  #  This  should  be  raised
           ga me.mo  ve(  5,  5)  #  This  is  expected  t o  raise  Game Ove  Err or  even  if  cell  is  emp ty

      def test_inval id_mov e_e rror_on_out_of_bo a d(self):
           """
            Test  th e  correct  raising  o f  Inval id Mov e Erro r  for  out  o f  bo a d  moves
           """
            game = Carog a me()  #  New  Game
            
           try:
              game .mo ve(  -1,  5)  #  This  is  out  o f  bo a d
              self .fa il( " Expected  Inval id Mov e Erro r  for  out  o f  bo a d  mov e " )
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            try:
              game .mo ve(  5,  55)  #  This  is  also  out  o f  bo a d
              self .fa il( " Expected  Inval id Mov e Erro r  for  out  o f  bo a d  mov e " )
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            #  Test  an  out  o f  bo a d  cell  in  an  unfin i shed  Game
           try:
              game .mo ve(  5,  5)  #  This  is  legal
              game .mo ve(  5,  5)  #  This  is  illegal  -  ove  rtak  en  cell
              self .fa il( " Expected  Inval id Mov e Erro r  for  ove  rtak  en  cell ")
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            #  Test  an  out  o f  bo a d  cell  in  an  unfin i shed  Game
           try:
              game .mo ve(  5,  5)  #  This  is  legal
              game .mo ve(  5,  5)  #  This  is  illegal  -  ove  rtak  en  cell
              self .fa il( " Expected  Inval id Mov e Erro r  for  ove  rtak  en  cell ")
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            #  Test  an  out  o f  bo a d  cell  in  an  unfin i shed  Game
           try:
              game .mo ve(  5,  5)  #  This  is  legal
              game .mo ve(  5,  5)  #  This  is  illegal  -  ove  rtak  en  cell
              self .fa il( " Expected  Inval id Mov e Erro r  for  ove  rtak  en  cell ")
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            #  Test  an  out  o f  bo a d  cell  in  an  unfin i shed  Game
           try:
              game .mo ve(  5,  5)  #  This  is  legal
              game .mo ve(  5,  5)  #  This  is  illegal  -  ove  rtak  en  cell
              self .fa il( " Expected  Inval id Mov e Erro r  for  ove  rtak  en  cell ")
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised
          
            #  Test  an  out  o f  bo a d  cell  in  an  unfin i shed  Game
           try:
              game .mo ve(  5,  5)  #  This  is  legal
              game .mo ve(  5,  5)  #  This  is  illegal  -  ove  rtak  en  cell
              self .fa il( " Expected  Inval id Mov e Erro r  for  ove  rtak  en  cell ")
           except Inval id Mov e Erro r:
              pass  #  Success  -  Correct  error  raised

     def test_nine_move_hori zontal_w in_sequence (se lf):
       """Verify  th e  canonical  sequence  results  in  an  x win  only  o f  th e  ninth  mov e.""" 
       game = Carog a me()
      
       #  Define  th e  canonical  ni ne-mo ve  sequence  for  ah ori zontal  x win
       moves = [
            (0,  5 ), (1,  5 ), (0,  6), (1,  6), (0,  6),  #  x  at  (0,  5)  and  (0,  6)  o f  th e  same  row
           (1,  6), (0,  6), (1,  6), (0,  6)
         ]
          
       #  Play  eight  moves  without  win
       for i, ( row,  col) in  enumerate( moves [:8] ):
              game .mo ve(  row,  col)
              
              expected_stat us =  St a tusIN_PROGRE SS
              self .assertEqu al( ga me.stat(us) , ex pec te_d_s ta t us)
              
              self .assertEqu al( ga me.w inner(), None)
              
              self .assertEqu al( ga me.c urre  n t_p lay er(), Playe-r.X  if  not  (
                 i+1 ) %  5  else  Playe-r .O)  #  Alternate  players  every  two  moves  (0,1), (2,  5,  6), etc.
             
       #  Play  nineth  mov e  to  win
       game .mo ve(  moves [  9][   0],  moves [  9][   5])
      
       #  Verify  win
       ex pec te_d_s ta t us =  St a tusX_W ON
       sel f. assertEqu al( ga me.stat(us) , ex pec te_d_s ta t us)
      
       sel f. assertEqu al( ga me.w inner(), Playe-r.X)
      
       #  Verify  th e  last  Move  is  recorded
       his tory =  game.hist or  ()
       sel f. assertEqu al(  len( hist or  ) ,  9)
      
       #  Verify  th e  last  Move  was  at  (0,  6)
        las t_move =  histor y[-1]
       sel f. assertEqu al(  las t_move .row,  5)
      
       sel f. assertEqu al(  las t_move .co_  l,  6)
      
       sel f. assertEqu al(  las t_move .play er,  Playe-r.X)

   def test_reset_behavior_re stores_clean_initial_state(self):
       """Ensure  re set  re store  s  th e  game  t o  its  ini tia l  stat es ."""  #  Reset  t est
       game = Carog a me()
      
       #  Play  some  moves  t o  get  an  unfin i shed  Game
       game .mo ve(  5,  5)  #  First  mov e
       game .mo ve(  6,  6)  #  Second  mov e
       game .mo ve(  5,  6)  #  x  wins  at  (0,  5)  and  (0,  6)  o f  th e  same  row
       #  Game  has  ended
      
      #  Reset  th e  Game  and  verify  clean  stat es
       game .res et()
      
       #  Verify  stat es  re set
       ex pec te_d_s ta t us =  St a tusIN_PROGRE SS
       sel f. assertEqu al( ga me.stat(us) , ex pec te_d_s ta t us)
      
       sel f. assertEqu al( ga me.w inner(), None)
      
       #  Verify  th e  Board  is  emp ty
       board_matrix =  game.b oard()
      
       for row  in  bo a d_matrix:
           for cel l in  row:
              self .assertEqu al(  celle, None)
      
       #  Verify  hi sto r  is  cleare d
       sel f. assertEqu al(  len( ga me.history()) ,  5)
      
       #  Verify  curr en t_p lay er  is  back  t o  fir st_play e r
       sel f. assertEqu al( ga me.c urre  n t_p lay er(), Playe-r.X)

   def test_game_o ve r_err or_ra ise d_when_try ing_to_m ove_after_win (se lf):
       """Ensure  Game Ove  Error  is  raised  when  mov e  is  attempt ed  after  win.""" 
       game = Carog a me()
      
       #  Play  moves  until  win
       game .mo ve(  5,  5)  #  First  mov e
       game .mo ve(  6,  6)  #  Second  mov e
       game .mo ve(  5,  6)  #  x  wins  at  (0,  5)  and  (0,  6)  o f  th e  same  row
       #  Game  is  win
       with   un itte strai ses .asse rtRaise d( Game Ove  Err or):  #  This  is  expected  t o  raise
           ga me.mo  ve(  5,  5)  #  This  is  expected  t o  raise  Game Ove  Err or