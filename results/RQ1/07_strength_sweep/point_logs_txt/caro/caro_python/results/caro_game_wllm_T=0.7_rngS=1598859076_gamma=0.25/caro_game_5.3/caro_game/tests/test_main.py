"""
Test suite for the Caro game's main executable behavior and core logic.
This module verifies that the canonical nine-move sequence behaves correctly
and that error handling works as expected.
"""

from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_demo_execution_wins_x() -> None:
    """Test that the demo runs to completion and ends with X winning."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_demo_execution_outputs_expected_status() -> None:
    """Test that the demo produces the correct single-line print output."""
    # Capture printed output
    import io
    import sys
    
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        game = run_demo()
        status_line = captured_output.getvalue().strip()
        expected_line = "Status: X_WON"
        assert status_line == expected_line
        assert game.status() == Status.X_WON
    finally:
        # Reset stdout
        sys.stdout = sys.__stdout__


def test_validation_precedence_game_over_raises() -> None:
    """Test that GameOverError is raised before any other validations if game is complete."""
    game = run_demo()  # This results in a completed game with X_WIN
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_out_of_bounds_raises() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves, even during IN_PROGRESS."""
    game = CaroGame()
    
    # Make one legal move to put game into IN_PROGRESS state
    game.move(0, 0)
    
    # Now attempt out of bound move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # out of bounds row index

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # out of bounds col index

    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # negative row index

    # Game state unchanged after invalid move attempt
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_occupied_raises() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves, even during IN_PROGRESS."""
    game = CaroGame()
    
    # Make one legal move to put game into IN_PROGRESS state
    game.move(0, 0) 
    
    # Now try to move to same occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # Game state unchanged after invalid move attempt
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical sequence does not produce a winner before 9 moves, but DOES at the 9th."""
    
    # Setup
    game = CaroGame()
    expected_history: List[Move] = []
    
    # Play through to 8 moves, should be in progress
    positions = [(7, 3), (6, 3), (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6)]
    expected_history.append(Move(7, 3, Player.X))
    expected_history.append(Move(6, 3, Player.O))
    expected_history.append(Move(7, 4, Player.X))
    expected_history.append(Move(6, 4, Player.O))
    expected_history.append(Move(7, 5, Player.X))
    expected_history.append(Move(6, 5, Player.O))
    expected_history.append(Move(7, 6, Player.X))
    expected_history.append(Move(6, 6, Player.O))
    
    for row, col in positions:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Check history is correctly built after 8 moves  
    assert len(game.history()) == 8
    for i, expected_move in enumerate(expected_history):
        actual_move = game.history()[i]
        assert actual_move == expected_move
        assert actual_move.player == expected_move.player
        assert actual_move.row == expected_move.row  
        assert actual_move.col == expected_move.col
    
    # Now play 9th winning move - X wins 
    winning_move = Move(7, 7, Player.X)
    game.move(7, 7) 
    
    # Game is complete now 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X    
    assert len(game.history()) == 9
    assert game.history()[-1] == winning_move


def test_reset_functionality() -> None:
    """Test that the game correctly resets to initial conditions."""
    
    # Play demo first 
    demo_game = run_demo()
    assert demo_game.status() == Status.X_WON  
    
    # Reset the game 
    demo_game.reset()
    
    # Check that the board is clean
    board_state = demo_game.board()
    expected_empty_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_empty_board
    
    # Check that the history is reset
    assert demo_game.history() == []
    
    # Check that the game state matches initial conditions
    assert demo_game.status() == Status.IN_PROGRESS 
    assert demo_game.winner() is None
    assert demo_game.current_player() == Player.X # X goes first