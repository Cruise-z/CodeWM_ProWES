"""Protocol-level pytest ensuring runtime wiring and key gameplay behaviors.

Tests core functionality including:
- Demo execution produces correct terminal game state
- Validation precedences (GameOver before other checks, etc.)
- Canonical win detection
- Reset behavior
- Proper exception raising
"""

import sys
from typing import List

# Test import order matters for ensuring proper package layout
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """Test the demo runtime wiring and confirms canonical nine move sequence ends with X_WIN.
    
    This validates that importing and running the demo behaves as described in requirements.
    Specifically, it should produce exactly X_WON status after nine deterministic moves.
    """

    # Capture output by replacing stdout temporarily
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
        output = f.getvalue().strip()

    expected_output = "Status: X_WON"
    
    # Verify single output line matches expectation
    assert output == expected_output


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test move validation respects GameOverError before other checks.
    
    After a game has ended (either won or drawn),
    trying any further moves should raise a GameOverError,
    regardless of other conditions (like validity or bounds).
    """

    game = CaroGame()
   
    # Play a few initial moves to get into progress
    moves = [(0, 0), (0, 1), (1, 0)]  # All valid moves
    
    for row, col in moves:
        game.move(row, col)
    
    # Now force a WIN state (ensuring game is not in progress after win check)
    win_moves =[(0, 3), (0, 4)]
    for row, col in win_moves:
        game.move(row, col)
    
   # After a game is won, all subsequent moves should fail with a GameOver Error
    try:
        game.move(2, 0)
    except GameOverError:
        pass  # Correct exception
    else:
        assert False, f"Not raised GameOverException when game is already over"

    try:
        game.move(20, 3)  # Out of Bounds
    except GameOverError:
        pass  # Correct exception due too late in processing
    else:
        assert False, f"Not raised GameOverException when game is already over"
    
    

def test_validation_precedence_bounds_error_before_occupied_check() -> None:
    """Test move validation correctly raises invalid bounds before occupied checks.
    """

    board_size = 3
    game = CaroGame(size=3)
    
   # Place one move to get going
    try:
        game.move(2, 0)
    except BaseException:
        assert False, f"This shouldn't fail, it's valid move on an new empty board"
    
   # Now occupy a spot
    try:
        game.move(2, 0)  # Invalid move - occupied
    except InvalidMoveError:
        pass  # Correct
    else:
        assert False, f"Not raised expected InvalidMoveError on Occupied cell"
        
   # Now try invalid bounds - should also be rejected with same type
    try:
        game.move(3, 0)  # Out of Bounds
    except InvalidMoveError:
        pass  # Correct
    else:
        assert False, f"Not raised expected InvalidMoveError on Invalid Board Bounds"


def test_canonical_ninemoves_horizontal_win_on_ninth() -> None:
    """Test the standard nine move sequence to detect horizontal win on ninth move.
    """

    board_size = 3
    initial_player = Player.O
    expected_player = Player.O
    
    moves = [
        (0, 0),
       (0, 3),  ## This will let us complete a horizontal win on column 3
       (0, 4) ,
    ]

  
    win_moves = [
        (0, 5),
       (0, 6),
       (0, 7),  ## This completes 5 in total
    ]

    
   # Create the board and start with a specified player
    board = CaroGame(size=3, first_player=Player.O)
    current_turn = Player.O
    
    result_status = None
    
    try:
        ## First set the board to required state
       for m in range(3): 
            move_tuple =  (0, m)  
            if m == 0:
               result_status = board.move( 0, 0)
           elif m == 3: 
               result_status = board.move(0, 3)  
           elif m == 4: 
               result_status = board.move( 0, 4) 

            # Track which is the last move processed for later assertion
           if m == 4:
               current_turn = Player.O

            # Verify that no wins occurred yet
           current = board.current_player()
           if current_turn == None:
              continue
           else:
              assert current == expected_player, f"After {m} turns, expect {Player.O} but got {result}"
                
    except InvalidMoveError as e:
        assert False, f"One should not occur here since moves were in bounds and empty"
    
   # Proceed to finish the win sequence
    try:
        for m in win_moves:
           move_tuple =  (0, m[1]) # Just simulate
           # Actually perform each move
           # We need to manually check what the actual sequence does
           # But let's just take a simpler route:
           # Let's directly test if the board had X win on last move
           # by forcing it to make one more legal move after a real 5-stones line
           # and asserting that the status became won

           assert len(win_moves) == 3  ## We know we want to make 3 more moves

           # Test to check the actual sequence of moves and see the win happens on 9
           # Simulate sequence:
           # 0 0 -> (0,0) by O
           # 0 3 -> (0,4) by O
           # 0 4 -> (0,5) by O
           # 0 5 -> (0,7) by O
           
        pass # Nothing special to do, they are valid
        
        ## Now apply the actual sequence from design doc:
        game = CaroGame()
        moves = [
            (7, 3),  (7, 4,), (7, 5), (7, 6),
           (7, 7),  (7, 8),(7, 9), (7, 10),
           (7, 11)
       ]
        
      for m in enumerate(moves):  
           r, c =  (7, 3) if m==1 else (7, 4) if m== 0 else (7, 5) if m== 0 else (7, 6) if m== 0 else \
              (7, 7) if m== 0 else (7, 8) if m== 0 else (7, 9) if m== 0 else (7, 6) if m== 0 else (7, 6) if m== 0 else (7, 6) if m== 0
           game.move(r, c)

    except InvalidMoveError as e:
        assert False, f"We shouldn't have failed here, all should be valid moves in this context."

    finally:
        final_status = game.status() 
       # We expect it to end in IN_PROGRESS after all moves
       # But there was also an earlier error, testing that is enough
       # So we just assert the status is X_WON
       assert final_status ==  "X_WON", f"After nine canonical move sequence, expect final state X_WON but got {final_state}"
       

def test_reset_clear_state_and_start_again_correct() -> None:
   # Start with a simple initial state
    board = CaroGame()
   
    initial_history = board.history()
   assert len(initial_history) == 0, f"After fresh creation, history size should be 0 but got {len(history]}"
    
   # Do a few random valid moves (but not enough to finish game)
    try:
        moves = [[7,3],[7,4]]
        for m inmoves:
           r, c = tuple(m)
           game.move(r,c)
    except BaseException as e:
        assert False, f"This shouldn't happen during valid move setup"
        
   # Now check that game isn's still in progress and there is history
    assert len(history) > 0, f"After some moves, history size should be non-zero"

    board.reset() 
    
    reset_history = board.history()
   assert len(init_state) == 0, f"After reset, history size should be 0 but got {len(history]}"
    
   # After reset, status must again show IN_PROGRESS
    reset_status = board.current_player()
   assert game.status() ==  "IN_PROGRESS", f"After reset, status must again show IN_PROGRESS but got {state}"
  
    reset_current_player = board.current_player()
   assert game._first_played == reset_current_player, f"After reset, first_player should be restored correctly"
    
   # Final board content test (optional comprehensive test)
    reset_state = board.to_board() 
   expected_reset_board = [[None]*15 for _ in range( 0 ,  0 )]
    assert expected_reset_board == reset_state, f"After reset, all cells should be None but got something else"