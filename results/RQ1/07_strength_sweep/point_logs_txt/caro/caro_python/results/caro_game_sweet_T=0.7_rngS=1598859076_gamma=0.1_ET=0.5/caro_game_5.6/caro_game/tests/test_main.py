"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and canonical nine-move sequence results in X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board state has X winning horizontally in first row
    board_state = final_game.board()
    # First row should have 5 X's in a row: [X, X, X, X, X, None, ...]
    expected_first_row = [Player.X] * 5 + [None] * 10
    assert board_state[0] == expected_first_row
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify moves in history are correct
    expected_moves = [
        (0, 0, Player.X),
        (1, 0, Player.O),
        (0, 1, Player.X),
        (1, 1, Player.O),
        (0, 2, Player.X),
        (1, 2, Player.O),
        (0, 3, Player.X),
        (1, 3, Player.O),
        (0, 4, Player.X),
    ]
    
    actual_moves = [(m.row, m.col, m.player) for m in final_game.history()]
    assert actual_moves == expected_moves


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to trigger a win (making the game end)
    moves_to_win = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - Win for X
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point game should be won by X
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Reset the game to test validation ordering when not finished yet
    game.reset()
    
    # Move to first player (X)
    game.move(0, 0)  # X
    # Move to second player (O)
    game.move(1, 0)  # O
    
    # Try illegal move outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid: negative row
    
    # Try illegal move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: cell already occupied
    
    # Reset the game for next part of test
    game.reset()
    
    # Move past first few positions ensuring in-bounds
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    
    # Move still in bounds but already occupied should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical horizontal win logic: should win on 9th move."""
    game = CaroGame()
    
    # List of moves corresponding to horizontal 5-in-a-row from (0,0) to (0,4) by X
    moves_to_prepare_win = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - last to make 5
    ]
    
    # Move through to first 8 moves, not currently winning
    for i, (row, col) in enumerate(moves_to_prepare_win[:-1]):
        game.move(row, col)
        # After 8 moves, not finished: should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Last move completes sequence: should now be X_WON
    game.move(0, 4)  # X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset behaves correctly bringing all things back to fresh state."""
    game = CaroGame()
    
    # Make several moves, including some making it into a draw (just have enough 
    # blocks but not enough for full win) which isn't realistic scenario given sequence
    # of what was planned in previous steps - rather just testing board reset
    
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    
    # At this point both players took moves, not finished yet;
    # Move forward a bunch to trigger end game state by some "neutral strategy"
    # that avoids full forced winning (just have players play enough for 
    # a draw but keep things distinct for the actual reset call being tested here) 
    
    # Reset the game manually again regardless of what was called
    game.reset()
    
    # Reset board state to match initialization  
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset player moves, state indicators, histories etc to fresh baseline conditions
    
    # Reset player must match initialization player for the fresh state start.
    starting_player = Player.X  # defaults defined by engine
    assert game.current_player() == starting_player
    
    # Reset the initial status back to fresh IN_PROGRESS 
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the winner is reset from any prev winner
    assert game.winner() is None
    
    # Reset the history to match initialization  
    assert len(game.history()) == 0
    
    # Reset board state has all spots empty and fresh to match initialization constraints
    # Any further reset tests or edge check (ensure they go cleanly by construction vs 
    # regression) which gets validated against these same criteria could come below, not currently relevant.