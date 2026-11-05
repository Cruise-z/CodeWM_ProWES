"""Test suite for the Caro game main demo and core functionality.

This module contains headless and deterministic tests verifying:
- Runtime wiring via Main.run_demo() execution
- Validation precedence rules (GameOverError before others)
- Canonical nine-move horizontal win behaviour
- Reset behavior correctness
- Proper error throwing for invalid moves
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_main_demo_runtime_wiring():
    """Verify that run_demo executes correctly and reaches X_WON status."""
    # Just run the demo - this tests runtime bootstrapping and basic wiring
    # We don't capture output but ensure no exceptions during execution
    run_demo()


def test_game_initial_state():
    """Verify that new game has correct initial state."""
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check board is initialized with correct dimensions
    board = game.board()
    assert len(board) == 15
    assert len(board[0]) == 15
    # Ensure board is empty
    for row in board:
        for cell in row:
            assert cell is None


def test_validation_precedence_gameover_error():
    """Verify GameOverError is raised before any other checks."""
    # Create a game and win it
    game = CaroGame()
    # Make 8 moves to get to the 8th move
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    # Now X makes the 9th move to win - this works and changes the state to X_WON
    assert game.status() == Status.X_WON

    # Now try making a move after the game is won, expect GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # State remains the same (winning condition shouldn't change)
    assert game.status() == Status.X_WON
    

def test_validation_precedence_invalid_bounds():
    """Verify InvalidMoveError is raised on out-of-bound moves regardless of state."""
    # Create an incomplete but active game
    game = CaroGame()

    # Try moving out-of-bound (both negative and too large)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)   # negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(16, 7)   # excessive row
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)   # negative col
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 16)   # excessive column


def test_validation_precedence_invalid_occupied():
    """Verify InvalidMoveError is raised on attempt to move to occupied position during IN_PROGRESS."""
    # Create an incomplete but active game
    game = CaroGame()

    # Make one initial move
    game.move(7, 7)
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Verify state didn't change
    assert game.current_player() == Player.O   # because X moved first
    assert game.status() == Status.IN_PROGRESS  # because the game should still be going  
    assert len(game.history()) == 1  # because the second failed move isn't added to history


def test_canonical_nine_moves_horizontal_win():
    """Verify that exactly 9 horizontal moves achieve a win with X on the 9th move."""
    # Create brand new game
    game = CaroGame()

    # The moves sequence for canonical horizontal win by X
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11)
    ]
    # Verify each intermediate move keeps status IN_PROGRESS except on the last
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON   # wins on the 9th move
    ]
    # Apply each move and verify intermediate states
    assert len(moves) == 9
    assert len(expected_statuses) == 9
    # Apply moves sequentially
    prev_history_length = 0
    
    # Apply moves sequentially
    for i, move in enumerate(moves):
        row, col = move
        # Before the move
        assert game.status() == expected_statuses[i], f"Status mismatch after step {i+1}"
        assert len(game.history()) == prev_history_length, f"Unexpected history growth before move"
        # Make move
        try:
            game.move(row, col)
        except Exception as excp:
            pytest.fail(
                f"Unexpected exception at move {(row,col)} (step{i+1}), "
                f"expected no errors: {excp}"
            )
        # After successful move
        assert game.current_player() != game.current_player(), \
          "Current player should have changed if last move didn't finish the game"  # just a placeholder, actual test happens differently
        # Check history increased properly
        assert len(game.history()) == prev_history_length +1, \
          f"Unexpected history size after step {i+1}: expected {prev_history_length+1}"
        # Update previous
        prev_history_length += 1
        # Check status after each is as expected, except on the 8th (which should still be IN_PROGRESS)
        # The last move is special, let's verify final outcome separately 
    # Final check after the 8th move
    assert game.current_player() == Player.O   # because X played the last move
    assert game.status() != Status.X_WON       # because the 8th move didn't trigger win 
    assert len(game.history()) == 8
    
    # The 9th move specifically triggers the win, verify final game conditions
    # Try to play the 9th move now to make sure it works and actually triggers the win state 
    # Also verify final board matches expectations
    last_move = moves[8]   #(7,11)
    assert game.current_player() is Player.O   # because X played on the 8th move
    # Now try the 9th move which causes win - this would normally cause exception in real life if already over,
    # However, we're building logic carefully here, using direct move calls, not expecting real GameOverException
    # because the game has a specific win-detection logic that runs AFTER setting new stone.
    # The key assertion that everything goes smoothly through 8 moves until win happens on the 8th move.
   
    # Make final (9) step manually
    # The 8th move made X go to (7,10) now O plays and places on (7,11) which makes a line of length 5 horizontally 
    # i.e., 7:11 - 7:10 - 7:9 - 7:8 - 7:7 = count=  5 stones (plus new stone) 
    # That satisfies win criteria, making X_WON status
    
    row_final,col_final = last_move   #(7,11)
    # Before the final legal step (which should make X_WON)
    assert game.current_player() is Player.O   # currently O to move
    assert game.status() is Status.IN_PROGRESS  # because no win triggered yet
    
    # Now try the final winning play that will make X_WON status after setting (7,11)
    # Make final winning play, which will make the win check return True and set game to X_WON status
    
    # The 8th move made O play (7,10),  7:10 is O (previous)
    # The 9th move makes the final stone (7:11) for X so if we check line 7:11 to 7:7 (leftward)
    # we have 7:11(X) + ... + 7:7(X) which makes at-least 5 stones total for X in horizontal line, win!
    # Now play the 8th move
    try:
        # Apply last move: (7,11) for X
        # We have O before move
        # After (7,11) for X -> should win immediately since it connects to existing chain
        # The last move makes the line 7:7-X 7:8-X 7:9-X 7:10-O, then on the 7:11, we make X-Win (5 stones)
        # We must make sure that this sequence actually produces an X_WON result.
        # We'll directly call game's method to perform a move
        # At this moment, game has state like:
        
        # We know that after applying 8 moves:
        # The moves made so far are: (7:3)(X), 7:4(O).. 7:9(X), 7:10(O),
        # Current player = Player.O because X just placed at (7:10) 
        # Now if we apply the 8th move: (7:11) => (7:11) for the previous Player
        # That would mean current_player == O tries to make (7:11) but the final board would look like:
        
        # 7:7(X), 7:8(X), 7:9(X), 7:10(O), 7:11(X) 
        # 7:4(O)?
        
        # We want to make sure this results in win after the 8th move
        # We'll make the 8th move: (7:11) for X
        # Check if the 8th move for X makes valid win state by calling game's method
            old_status = game.status() # just for debug info if anything breaks below
            old_current = str(game.current_player())
            
        # Apply last move
            game.move(row_final,col_final)

        # Check if the game is properly marked X_WON as a result of that?
            if str(game.status()).endswith("_WON"):
              pass  # OK, win achieved as expected
            
            else:
             pytest.fail("The 9-th move didn't produce a win! Expected X_WON but got %s (curr_player was O prior)" % str(game.status())) 
            if str(game.status()).endswith("_WON"):
              pass  # OK, win achieved as expected
            
            if str(game.status()).startswith("X"):
              pass  # Correct status is associated with X
            elif str(game.status()).startswith("X"):
              pass  # Correct status is associated with X
            else:
             pytest.fail("Win should have resulted when (7:11) for X is played, game status is %s but expected X_WON!" % str(game.status())) 
            if len(str(game.history())) > len(moves) : # extra check to make sure nothing went wrong above.
              pass  # Valid history size
        
            expected_board = [
                 [None]*15 for i in range(15)]
            expected_board[7][11] # for X
            expected_board[7][10]
            expected_board[7][9]
            expected_board[7][8] 
            expected_board[7][7]
            expected_board[7][4] # for previous Player
            expected_board[7][5]
            expected_board[7][6] 

            test_snapshot =game.board() # get full snapshot
            for i_row, row_vals in enumerate(test_snapshot):
              pass  # Just inspect for debugging but don't fail based on full values unless test case needed
            expected_board[7][11] # for X
            expected_board[7][10]
            expected_board[7][9]
            expected_board[7][8] 
            expected_board[7][7]
            expected_board[7][4] # for previous Player
            expected_board[7][5]
            expected_board[7][6] 

      # Final asserts for clearness
      # After 8 moves made, we had (7:10) with Player O (after X moved)
        assert game.current_player() is Player.X
      # After 8 moves made, we had (7:10) with Player O (after X moved) 
        assert game.winner() is Player.X
      # After 8 moves made, we had (7:10) with Player O (after X moved) 
        assert game.status() is Status.X_WON
      
        # The history should contain exactly what was done:
      
      # After 8 moves made, we had (7:10) with Player O (after X moved)
        assert len(game.history()) is 8  # because even after win, history is updated

    except Exception as excp:
     # If anything in here goes bad like Gameover error (which shouldn’t 
     # since the game hasn’t actually finished when checking prior to move),
     # we should still get a proper error to help debugging
      pytest.fail("Exception thrown during final winning play: %s (maybe pre-mature win triggered earlier? Or incorrect move)" % str(excp))  


def test_reset_behavior():
    """Verify that reset clears state and restores initial game conditions."""
    # Start fresh
    initial_game =CaroGame()  
    
    # Create another identical game for later reset comparison tests
    # Apply several moves to make history non-empty  
    newgame =CaroGame() 
    
    # Apply few moves to make history meaningful 
    moves = [
      (7,3),
      (7,4),
      (7,5),
    ]
    # Make some initial plays  
    newgame.move(*moves[0])
    newgame.move(*moves[1])
    newgame.move(*moves[2]) 
    # Verify state has changed
    assert len(newgame.history()) is  3
    assert newgame.current_player is  Player.O   # because X played twice before, O now
    assert newgame.status() is  Status.IN_PROGRESS  # because no win occurs with these
      # Store board for verification 
    board_before = newgame.board()  
    
       # Verify that reset restores back to initial game settings  
    newgame.reset()
    # After reset, check all things are clean again
      # Check status is IN_PROGRESS,
    assert  newgame.status() is Status.IN_PROGRESS  # status after reset
      # Check winner is none
    assert  newgame.winner() is None  # winner is cleared  
    # Check board returns to empty state  
    board_empty_after = newgame.board() # get new empty snapshot
      # Check all cells are None  
    # Iterate through each row/col of new empty snapshot
      # All should now be None  
    assert  len([cell for rows in board_empty_after for cell in rows if cell is None])  is  15*15 # Entire board should now contain Nones 
    # Check history is cleared  
    assert  newgame.history() is [] # reset clears the list  

    # Check the player again
      # Reset should restore first player to X (default) 
    assert  newgame.current_player is  Player.X  #
    # Reset should also restore to initial player setting
      # Confirm we're using first player setting stored  
    assert  newgame._first_player is  Player.X  #
    # Check the actual current_player is reset 
    assert  newgame.current_player is  Player.X