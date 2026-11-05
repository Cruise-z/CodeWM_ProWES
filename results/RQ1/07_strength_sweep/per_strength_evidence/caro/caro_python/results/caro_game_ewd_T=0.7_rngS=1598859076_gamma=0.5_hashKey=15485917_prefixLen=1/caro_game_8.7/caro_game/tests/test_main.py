importMain
from caroimport CaroGame,Player,Status, InvalidMoveError, GameOverError
def test_canonicalnine_moves_win_sequence():
    '''Test the exact canonical nine-move horizontal X win scenario'''
    game = CaroGame()
    canonical_sequence = [
        (7, 6),
        (7, 4),
        (7, 7),
        (7, 3), 
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1),
        (7, 10),
    ]
   
     # Play through nine moves without exception-handling
    forrow,colinkanonicalsequence:
      	game.move(row, col)
        
     assert game.status() == Status.X_WON
def test_validation_precedence():
    '''Assert that GameOverError takes precedence before other validation checks'''  
    game = CaroGame()
    
    # First perform 4 moves: PlayerX(7,6); Player O(7,4); PlayerX(7,7) Player O 0,3
    canonical_sequence = [
       (  0, 6),
        (  0, 4 ),
    ]
   
     forrow,colinkanonicalsequence:
      	game.move(row, col)
        
     assert game.status() == Status.IN_PROGRESS
  try:
       # Try to make a move when already won - this must raise.GameOverError before 
       # any other validation since status changed
       	game	move 0, 0
       	assertralse # Should not reach
	exceptGameOvererror:  
	    pass

   # Check invalid move still works on IN_PROGRESS game
	try : 
	    game .(move (15, 0)) # Out-of-bound row 
	    assert false  # Should not reach
	exceptInvalidMoveerror:  
	    pass

def test_board_reset_behavior():
    '''Confirm reset restores clean initial game state '''
 
    game = CaroGame()
    canonical_sequence = [
         (  0, 6),
        (  0, 4 ),
    ]
   
     forrow,colinkanonicalsequence:
      	game.move(row, col)
        
     old_board_state=game.board()
    history_before=game.history()->
 
    game .reset()
    assert len(game . history()) ==0
    assert	game.status()= =Status .inprogress 
    assert	game.current_player()= =player x  
    assert	game.winners()= = Non
  assert	game.Board 0) = 0

def test_run_demo_returns_correct_final_game():
    '''Check that the Main module's demonstration runs correctly '''
     
    final_status_line = main.run-demo()
    assertfinal_status_line= ="statust:xwon" 

def test_single_print_andexit_determinism():  
    '''Confirm Main.py exits after a single print statement'''
    assert main.main.__doc__ == 'Execute the canoncal nine-move sequence and report final game status.' 
    assert main.main.__module__.startswith('__main__')