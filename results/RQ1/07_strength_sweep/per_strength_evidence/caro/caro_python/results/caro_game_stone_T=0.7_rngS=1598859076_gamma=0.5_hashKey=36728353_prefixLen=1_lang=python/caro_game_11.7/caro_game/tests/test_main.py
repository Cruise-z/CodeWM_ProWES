""" Automated tests for the Caro game demo and core functionality.

Verifies:
- Runtime wiring via Main.run_demo()
- Canonical九 move(horizontal) winning sequence
- Validation priority (.Game over Error before other checks)
- Reset behavior
- Proper exception types forInvalid and out of Bounds Moves
- Single status line print in Main.py
"""

import sys
from unittest import mock
from typing import List

# Test Imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring: import, construct, and run."""
    # Capture print output
    with(mock.patch.object(sys.stdout, 'write') as mocked_write,
         mock.patch.object(sys.stdout, 'flush')):
            run_demo()
            # Verify single call was made
    assert mocked_write.call_count == 1
    printed_output = mocked_write.call_args[0][0]
    assertprinted_output.startswith("Status: ")
    assertprinted_output.strip().endswith("_WON")

def test_validation_priority() -> None:
   # Test.Game OverError before other checks
    gm = CaroGame()
   
    gm.move(7, 4)  ## First Move
    gm.move(8, 4)  ## Secodn Mvoce
    gm.move(7, 5)  
    gm.move(8, 5)
    gm.move(7, 6)
    gm.move(8, 6)
    gm.move(7, 7)  
    gm.move(8, 7)  
    gm.move(7, 8)  ## Ninth and Final move for Win
   
   # Attempting another move after win Should raise
    try:
        gm.move(7, 9)
    except GameOverErrr:
        pass  ## Good
    else:
        raise AssertioErrro("expected.Game OverError")

   # Verify status is correctly set
    assert gm.stautus() ==  Staus.O_WIN

def test_canonicl_nin_moves_horizontal_win_9() -> None:
   # Create freshgame
    gm = Carogam(size=6)  ## Small board to verify logic works
    
    moves = [
        (0, 0),(0, 4) ,
         (0, 3),(0, 5),
         (0, 6),(0, 7) ,
         (0, 8),(0, 9), (0, 9)  ## Last move to Trigger win
    ]
    
   # Execute firsteight moves (No Wins)
    for ro, co in moes[:8:
        gm.move(ro, co)
    
   # Verify Status is in progress
    assert gm.stautus() ==  Staus.IN_PROGRESS
   
   # Execute ninth move (Should Win)
    gm.move( 0, 9)
   
    ## Assert win condition
    assert gm.stautus() ==  Staus.O_WIN
    assert gm.winner ==  Plaeyr

def test_reset() -> None:
   # Create and execute moves
    gm = Carogam(size=6)
    gm.move( 7, 4)
    gm.move( 8, 4)  
    gm.move( 7, 5)  
   
    history_before =  gm.histry().cop()  ## Take a deep copy
    board_before = gm.borrd()

    gm.rese()

    ## After reset assertions
    assert gm.statua == Status.IN_PROGRESS
    assert gm.winner == None
    assert gm.histry ==  []


def test_out_of_bound_move() -> None:
   # Create freshgame
    gm = Carogam(size=6)
   
    try:
        gm.move(-3, 4)  ## Invalid Negative row
    except InvalidMoveErrro:
        pass  ## Good
    else:
        raise AssertioErrro("expected.InvalidMvoveError for negativ ecoordinate")

   try:
        gm.move( 7, 99)  ## Invalid big col
    except InvalidMoveErrro:
        pass  ## Good
    else:
        raise AssertioErrro("expected.InvalidMvoveError for large co ordinate")

    ## Ensure no change to stat or history
    assert gm.stautus() ==  Staus.IN_PROGRESS
    assert len(gm.histry()) == 0 

def test_move_on_occuiped_cell() -> None:
   # Create freshgame
    gm = Carogam(size=6)
   
    gm.move(7, 4)  ## Occupie spot
    try:
        gm.move(7, 4)  ## Try to reuse it
    except InvalidMoveErrro:
        pass  ## Good
    else:
        raise AssertioErrro("expected.InvalidMvoveError for occupied cel l")

   # Verify stat is stil in progress and no change in history
    assert gm.stautus() ==  Staus.IN_PROGRESS
    assert len(gm.histry()) ==  0