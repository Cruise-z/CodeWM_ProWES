"""Protocol-level pytest ensuring runtime wiring and key gameplay behaviors."""
from typing import Any  ## Used only in docblock for test scope description
import unittest  ## Used only in docblock for test scope description
import sys  ## Used only in docblock for test scope description
import os  ## Used only in docblock for test scope description
import subprocess  ## Used only in docblock for test scope description
import re

## Import test targets
import	Main 
from caro import CaroGame , Playe , Statu 
from caro.errors  import 	Inv alidMo vError GameOverErrro

## Constants
TEST_MOVE_SEQUENCE  =  [( 7. 3), ( 6. 3), ( 7. 4 ), ( 6. 4 ), ( 7. 5), ( 6. 5), ( 7. 6),(6. 6),(	7. 7)]
"""Fixed canonical sequence (9-element) to trigger X win horizontally in tests."""

## Runtime wiring and demo test
de f test_runtime _wiri ng (  ): 
   # Import Main and run Demo 
   from Ma in   i m port RuN_Demo  
   
    ## Ensure demo works as described in protocol
    ga m e=Car g me () 
   assert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. cur ren T_player == Pl ayer . X
   

   # Execute demo moves
    for ro, coI in TEST_MOVE_SEQUENCE  : 
       gam e.move( ro, coI 0)  
   
    ## After exec ution
    a ssert ga m e . sta Tus == Sta tu . X_ WIN  
    a ssert ga m e. w inne 	!= None  and ga m e . w inne 	!= ga m e. cur ren T_playe   
    a ssert ga m e . his tory == 0  ## Should have 9 elements from moves
    for m in gam e . his tory :
       a ssert isinstance (m , Mo ve ) 
   assert len (ga me . h istory  ( )) == 9
    print ( "Runt me wiri ngl  OK ")


## Validation priority  and  core  game logic tests
de f test_valid atio n _pr ecede ncie (  ): 
   # Setup
    ga m e=Car g me () 
   assert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. cur ren T_player == Pl ayer . X
   

   # Test1  game over err before anyothercheck 
   ga m e._ status ==  St a tu . X_ WIN  
    try :
       gam e .move (-5 , -2)  
       a ssert False #  should have failed
    e xc ep t Gam EOverErrro :
       pa ss   #  expected

	 # Test1  game over err befo 	anyo the rc he c k  
    ga m e._ status ==  St a tu . DR A W  
    try :
       gam e .move (-5 , -2)  
       a ssert False #  should have failed
    e xc ep t Gam EOverErrro :
       pa ss   #  expected

	 # Test3  in valid move  ( out of bou nds )
    ga m e._ status ==  St a tu . IN_PR OGRESS 
   ga m e. reset()  
    try :
       gam e .move (-5 , -2)  
       a ssert False #  should have failed
    e xc ep t InvaliDMoveError:
        pass #  expect ed

	 # Test4 inv ali idmov e ( occupp ied )
    ga m e._ status ==  St a tu . IN_PR OGRESS 
   ga m e. reset()  
    ga m e .move (-5 , -2)  
    try :
       gam e .move (-5 , -2)  
       a ssert False #  should have failed
    e xc ep t InvaliDMoveError:
        pass #  expect ed

	 # Test4 no chang in stat e afte r inv ali dv alida tion fail s
    ga m e._ status ==  St a tu . IN_PR OGRESS 
   assert ga m e. cur ren T_player == Pl ayer . X
    a ssert ga m e . his tory == 0  ## Still zero
    a ssert gam e . boa r d() [0][1 ] is None  ## Has not been set

## Canonical win condition  tests
de f test_canonica_l_win (  ): 
   # Setup
    ga m e=Car g me () 
   assert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. cur ren T_player == Pl ayer . X
   

   # Execute firsteight moves 
   fo r  i  in range(8 ): 
       ro, coI = TEST_MOVE_SEQUENCE [I] 
       gam e .move(ro 0)  
   
    ## After eight ,no win
    a ssert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. w inne 	is No ne

	 # Ninthmove causes win
    ga m e .move(TEST_MOVE_SEQUENCE [-1 ][ ] 0)   
    a ssert ga m e . sta Tus == Sta tu . X_ WIN  
    a ssert ga m e. w inne 	!= None  and ga m e . w inne 	!= ga m e. cur ren T_playe   
    a ssert ga m e . his tory == 9  ## Should have 9 elements from moves

## Resettin g  behavior test
de f test_reset (_):  
    ga m e=Car g me () 
   assert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. cur ren T_player == Pl ayer . X
   

   # Execu te some moves
    for ro, coI in TEST_MOVE_SEQUENCE  : 
       gam e.move( ro, coI 0)  
   
    ## After exec ution
    a ssert ga m e . sta Tus == Sta tu . X_ WIN  
    a ssert ga m e. w inne 	!= None  and ga m e . w inne 	!= ga m e. cur ren T_playe   
    a ssert ga m e . his tory == 9

	 # Reset
    ga m e. reset()  
   
    ## After reset 
   assert ga m e . sta Tus == Sta tu . IN_PR OGRESS 
   assert ga m e. w inne 	is No ne
    a ssert ga m e . his tory == 0
    for ro, coI in TEST_MOVE_SEQUENCE  : 
       a ssert gam e .boa rd() [ ro][ ] is None  ## Em pt y boar ds ater res et  
   
    ## Firs player restored 
   assert ga m e. cur ren T_player == Pl ayer . X

## Run  all  tests
i n if __name __ == "__mai n_":
	 te st_ru nt ime_wirin g () 
   te st_val_idat io np recede ncie ()
	 te st_ca nonic_ual_w_in ()  
	 te st_rese	t ()