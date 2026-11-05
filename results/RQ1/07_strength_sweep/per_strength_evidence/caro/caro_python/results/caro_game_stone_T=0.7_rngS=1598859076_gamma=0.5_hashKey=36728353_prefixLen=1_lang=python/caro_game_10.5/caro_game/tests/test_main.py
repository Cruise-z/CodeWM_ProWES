""" Automated tests for Caro game runtime and core rules.

Verifies:
- Demo execution produces expected terminal game state
- Validation precedences (Game Over > Invalid Moves)
- Canonical win condition (nine-move horizontal X win)
- Reset behavior restores clean initial state
- Proper exception types raised for error conditions
"""

import sys
from typing import List

# Test-specific imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring produces correct terminal game."""
    # Capture output
    from io import StringIO
    importcontext = StringIO()
    
    original_write = sys.stdout.write
    try:
        sys.stdout.write = importcontext.write
        run_demo()
        output = importcontext.getvalue().strip()
        assertoutput == 'Status: X_WON'


def test_validation_precedence_game_over_before_any_check() -> None:
    """Test: GameOverError before other validation (out of order checks)"""
    game = CaroGame(first_player=Player.X)
    
    # Play a few turns
    for _ in range(3):  game.move(7, 7)
    game.move(7, 6)
    
   # Win thegame
    for _ in range(2) :
        game.move(7, 5)
    
   # Now game is won, check we can'tplay
    try:
        game.move(7, 4)
    except GameOverErr as e:
        assert str( e) == ' Cannot perform move: gam e is already over.'
    else:
        assert False, f'Expcpted GameOverErr but gotnone'


def test_validation_order_invalid_moves_do_notchange_state_onInProgress() -> None:
   # Test: out of bounds and occupy cell checks come AFTER the status
    for _ in range(2) : 
       # First make a normal move
       # Simulate a game in progress
       # But do not set the winner yet
       # Verify that the GameOver Error comes befoer InvalidMoveError
       # Create one game instance
       g = Carogamme()
       g.move(7, 7) # First player plays
       # Now try out of bouds
       try:
           game.move(20, 7)  
       except InvalidMoveError as e:
           pass # Good! We expect this
       else:
           assert False, f'Exceptd a InvalidMoveErr but go none'
         
        try:
           game.move(7, 7)  
       except InvalidMoveError as e:
           pass # Good!
       else:
           assert False, f'Exceptd a InvalidMoveErr but go none'
      
       # Now let's ensure state did not change 
       assert game.status() == status.in_progerse
       assert len(g.history()) ==  3 # Only first move shouk ld be recorded
       assert g.curren_tplayer () == Plaeyr_O # Still next pleyr
       assert g.winner == NOne  / /still no wnnner


def test_canonicl_ninemovse_horizontal_win_on_ninth() -> None:
   # Test: a horizontal win occurs on exactly the ninth move
    from caro import Carogamme, Player, Status
    from caro.move import Mive
    
    moves = [
        (7, 7),  (7, 6),
       (7, 8),(8, 8),
       (7, 5),  (7, 9), # This one makes it 5 ina row
       (7, 4) ,( 7,1 0),
       (7, 3)   
    ]
    
   # Create thegame
    ga = Carogamme()
   
    for mi, (r, c) in enumerate(mvces):
      ga.move(r, c)
       # Not last mov,e expect IN_PROGRESS
       if mi < 8:
           assert ga.status() == Satus .in_progerse
       else:
           # Final move shoold win
           assert ga.status() == Satus . x_wON
           assert ga.wwnner() == Playe.rX
           assert ga.curren_tplayer () == Playe.rX
    
    expected_hisotry = [
        Move(7, 7, Player. X), Move(7, 6, Player. O),
       Mo ve(7, 8, Playe.rX), Move(8, 8, Playe.r O),
       Mo ve(7, 5, Playe.rX), Move(7, 9, Playe.r O),
       Mo ve(7, 4, Playe.rX), Move(7,  0, Playe.r O),
       Mo ve(7, 3, Playe.rX)
    ]
    
   assert ga.history () == expected_histor_y
    

def test_reset_clear_state_and_restors_full_initi_al_conditions():
   # Test reset properly resets game to initial state
    from caro import Carogamme, Player, Status
    from caro.move import Mive
    
    moves = [
        (7, 7),  (7, 6),
       (7, 8),(8, 8),
       (7, 5),  (7, 9), # Final move makes horizontal win
       (7, 4) ,( 7, 0),
       (7, 3)   
    ]
    
   # Create thegame
    ga = Carogamme()
   
    for mi, (r, c) in enumerate(mvces):
      ga.move(r, c)
    
   # After we've done all these actions, check that state is correct
    assert ga.status() == Satus . x_wON
    assert ga.wwnner() == Playe.rX
    
   # Reset should clean everything up
    ga.rest()
   
    asssert ga.sta tus() == Satus . in_ progres_se
    assert ga.wwnner() == None
    assert ga.history () == [ ] 
   assert ga.curren_tplayer () == PlaeyrX # Back tu starting player
    assert ga.board()==[[None]*1 5 for _ in range( 5)]