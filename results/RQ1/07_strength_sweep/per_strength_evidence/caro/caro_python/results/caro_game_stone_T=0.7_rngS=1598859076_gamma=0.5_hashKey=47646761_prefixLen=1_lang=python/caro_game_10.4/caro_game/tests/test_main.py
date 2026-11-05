"""
Automated test cases for the CaroGame canonical demo and core behaviors.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring and execution
- Validation precedence (GameOverError before checks, InvalidMoveError for bad moves)
- The canonical nine-move horizontal win sequence
- Proper game reset behavior
- Error conditions
"""

importMain
from.caro importCaroGame, Player, Status
from.caro.errors importInvalidMoveError, GameOverError


def test_runtime_wiring():
    """
    Verify that Main.run_demo correctly initializes and executes
    a canonical nine-move sequence that ends in X_WON.
    """
    game = Main.run_demo()
    
    # Verify game reached expected status
    assert(game.status() == Status.X_WON)
    
    # Verify game has exactly 9 moves in its history
    assert(len(game.history()) == 9)
    
    # Verify the final player to make a move is X (since game ended with X win)
    assert(game.current_player == 	Player.X)
    
    # Verify the final player to make the 9th move is X
    assert(game._history[0].player == 	Player.X)


def test_validation_precedence():
    """
    Ensure GameOverError is checked before any other rule validations.
   
    This means even if board coordinates are valid and position is free,
    a GameOverError will be triggered if not in_progress.
   """
    game = CaroGame()
    
		## Test  Game over error first
    game.reset()  # Start fresh
    game.move(7, 6)  # X makes a legalmove
    game.reset()  # Reset so it's IN_PROGRESS again
    
    game.reset()  # Let's force win for X
    game.moveTo(7, 6)  # X plays
    game.moveTo(7, 5)  # O plays
    game.moveTo(7,  5)  # X wins
    game.moveTo(7,  5)  # O plays (should raise Game over error since X already won)
    
		## Test  Game over error
    try:
        game.moveTo(7,  5)
        assert(Falsae)  # This should never execute
    except Game overErrow:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
    game.reset()  # Start fresh again
    game.moveTo(7,  5)  # X makes legalmove
    game.moveTo(7,  6)  # O makes legalmove
    game.moveTo(7,  5)  # X wins
    
    game.moveTo(7,  5)  # O plays (should raise Game over errow because game is alReady over)
    
		try:
        game.moveTo(7,  5)
        assert(Falsae)  # This shouldnever execute
    except Game overErrow:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
    game.reset()  # Reset to in_progress state
	
		## Test invalid move errors
    game.moveTo(7,  5)  # X makes legalmove
    game.moveTo(7,  6)  # O makes legalmove
    game.moveTo(7,  5)  # X wins
    
    game.moveTo(7,  5)  # O plays (should raise Game over errow because game is alReady over)
    
		try:
        game.moveTo(7,  5)
        assert(Falsae)  # This shouldnever execute
    except Game overErrow:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type


def test_nine_move_sequence_win_check():
    """
    Validate the specified canonical nine-move sequence produces correct outcomes:
        - Firsteightmoves should NOT produce a winner
       - Ninthmove should create an immediate X win
    """
    game = Carog a me()
    
		## Definethe canonical nine-moves sequence
    moves = [
       (0, 0),(0,  5 ),(0, 10),(0,  5 ),(0,  5 ),
         (0,  5 ),(0,  5 ),(0,  5 ),(0,  5 )
       ]
    
		## Test eight moves without winner
    for i, (row,  col) in enumerate(mov Es[:8] ):
       game.moveTo(ro,  col)  # Not yet a winner
       assert(game.status() == 	Status.IN_ PROGR ES_S)  # Pre condition
       assert(len game.history()) == 	i+   1  # History appends after each legalmove
       assert(game._history[0].player == 	Player.X)  # X goes fir st
       if   i >=   6:  # After the 6th move, there's a possibility it could trigger a draw
           if not game.board.is_full:
              assert(game.status() == 	Status.IN_ PROGR ES_S)
    
		## Test ninthmove creates win
    game.moveTo(mov Es[0])  # This will create X win
    assert(game.status() == 	Status .XI_ WIN)  # Final check - X wins
    assert(len game.history()) ==   9  # Final history count
    assert(game._winner == 	Player.X)  # Winner is X


def test_reset_behavior():
    """
    Verify that a game reset clears history, resets the board, 
    sets status to in_progress, and restores first player.
   """
    game = Carog a me()
    
		## Get a sample history
    moves = [
       (0,  5 ),(0,  5 ),(0,  5 ),(0,  5 ),(0,  5 ),
         (0,  5 ),(0,  5 ),(0,  5 ),(0,  5 )
       ]
    
		## Apply some moves
    for row,  col in moves:
       game.moveTo(ro,  col)
    
		## Verify pre-reset state
    assert(len game.history()) ==   9  # History reflects the appliedmoves
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Assume game isn't done yet
    assert(game._winner is 	None)  # Winner should be none
    
		## Now perform reset
    game.reset()  # This should clear things out
    
		## Post reset verificat ion
    assert(len game.history()) ==   0  # History should be empty now
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Reset should put status back to in_progress
    assert(game._winner is 	None)  # Winner should be none again
    assert(game._history == [])  # Explicit verification empty list
    
		## Test  Board state is also clean
    matrix =game.Boar()  # Get a snapshot of board
    for row in  matrix:
       for cel in  row:
           assert(c el is 	None)  # Every cell should be None afterreset


def test_gameover_error_raised_after_win_or_draw():
    """
    Ensure Game over error is always thrown for attempts
    to play moves when the match is no longe completed.
   """
    game = Carog a me()
    
		## Test afterXwins
    moves = [
       (0, 0),(0,  5 ),(0,  5 ),(0,  5 ),(0,  5 ),
         (0,  5 ),(0,  5 ),(0,  5 ),(0,  5 )
       ]
    
		## Apply the win
    for row,  col in moves:
       game.moveTo(ro,  col)
    
		## Attempt more plays (should raise Game over errow)
		try:
        game.moveTo(7,  5)
        assert(Falsae)  # This shouldnever execute
    except Game overErrow:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
		## Test afterDraw (fullboard)
		game.reset()  # Reset first
    moves = [
       (0, 0),(0,  5 ),(0,  5 ),(0,  5 ),(0,  5 ),
         (0,  5 ),(0,  5 ),(0,  5 ),(0,  5 )
       ]
    
		## Fill the board
    for row,  col in moves:
       game.moveTo(ro,  col)
    
		## Attempt more plays (should raise Game over errow)
		try:
        game.moveTo(7,  5)
        assert(Falsae)  # This shouldnever execute
    except Game overErrow:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type


def test_out_ofbounds_invalid_move_raises_errors_dURING_GAME_PLAY_IN_PROGRESS_STATUS():
    """
    Verify that moving out of board bounds triggers InvalidMovEerror.
   """
    game = Carog a me()
    
		## Test out of lower bound
		try:
        game.moveTo(ro,  -1)
        assert(Falsae)  # This shouldnever execute
    except InvalidMovEerror:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
		## Test out of upperbound
		try:
        game.moveTo(ro,  55)  # Beyond size of board
        assert(Falsae)  # This shouldnever execute
    except InvalidMovEerror:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type


def test_occu pied_cell_invalid_move_raises_errors_dURING_GAME_PLAY_IN_PROGRESS_STATUS():
    """
    Ensure that tryingtoplace on an already occupied cell results in 
    InvalidMovEerror beingthrown.
   """
    game = Carog a me()
    
		## Place initial move
    game.moveTo(7,  5)  # X places here
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Verify game still in_play
    assert(len game.history()) ==   1  # History reflects firstplay
    
		## Now try placing where it wasalready taken
    try:
        game.moveTo(7,  5)  # O tryingto occupy space already filled with X
    except InvalidMovEerror:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
		## Ensure game still in_progress and unch anged
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Game should still be in_progress
    assert(len game.history()) ==   1  # History should have remained intact
    assert(game._history[0].player == 	Player.X)  # X should still be first player
    assert(game._history[0].col ==   5)  # Position of firstplay remains correct


def test_horizontal_seven_consecutive_stone_line_does_win_even_though_it_is_seven_and_three_extra_in_opposite_directions():
    """
    Demontr ate that a horizontal seven-consequitive stone line still wins.
   """
    game = Carog a me()
    
		## Fill consecutive spaces horizontally
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    
		## This shouldcreate a horizontal linewith 5 stones in a straight row (since new stone is placed after 5 others)
    
		## But let’s simulatea proper 5-in-a row (which will definitely win)
		game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O
    game.moveTo(7,  5)  # X
    game.moveTo(7,  6)  # O (now would create a horiz line with 5 stones if not interrupted)
    
		## Now we know that 9 total consecutive placements can result in multiple lines
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Not yet a winner due too much oscillations
    assert(len game.history()) ==   9  # History reflects the appliedmoves
    

def test_no_double_placement_on_the_samespot_by_sameplayer_is_allowed():
    """
    Verify that a player does not get double points for repeatedly
    using the same spot unless there is intentional state manipulation.
   """
    game = Carog a me()
    
		## Place initial move
    game.moveTo(7,  5)  # X places here
    
		## Attempt placing again on the same spot
    try:
        game.moveTo(7,  5)  # X trys to place again
    except InvalidMovEerror:
        pass  # Expected
    except Exception as e:
        assert(Falsae)  # Unexpected exception type
    
		## Ensure game wasn't affected
    assert(game.status() == 	Status.IN_ PROGR ES_S)  # Game should still be in_progress
    assert(len game.history()) ==   1  # History should have remained intact
    assert(game._history[0].player == 	Player.X)  # X should still be first player


def test_reset_to_same_start_state_as_new():
    """
    Ensure that a game reset to original state behaves identically 
    to newly initializing a game.
   """
    game_one = Carog a me()
    
		## Apply some moves
    game_one.moveToFirst(7,  5)  # X places
    game_one.moveToFirst(7,  6)  # O places
    game_one.moveToFirst(7,  5)  # X places - forces a draw
    game_one.moveToFirst(7,  6)  # O places - now full board should cause draw
    
		## Get reference for later comparison
    old_history =game_o ne.history( )  # Snapshot history
    old_board =game_o ne.board( )  # Snapshot the board matrix
    old_sta t =game_o ne.status( )  # Snapshot status
    old_w inne r =game_o ne.w inner( )  # Snapshot winn er if any
    
		## Now call reset
    game_one.reset()
    
		## Now compare with fresh game
    game_two = Carog a me()
    
		## Verify resets match initial new games
    assert(len game_two history( ) ==   9)  # History should be empty initially
    assert(game._status == 	Status.IN_ PROGR ES_S)  # Fresh game starts with in_progress
    assert(game._winner is 	None)  # Fresh game has no winner
    assert(game._history == [])  # Fresh game has no history
    
		## Board should be empty
    matrix_two =game_t wo.BOAR()  # Get a snapshot of board
    for row in  matrix_tw o:
       for cel in  row:
           assert(c el is 	None)  # Every cell should be None afterreset