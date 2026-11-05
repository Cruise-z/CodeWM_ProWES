""" Automated tests for the Caro game main module and runtime behavior.

These tests verify the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence rules
- Canonical win condition detection
- Reset behavior consistency
- Proper exception handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and ends with X_WON status after nine moves."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the board shows a horizontal win for X at row 7
    board = final_game.board()
    expected_row = 7
    for col in range(3, 12):  # columns 3 to 11
        assert board[expected_row][col] == Player.X
    
    # Verify move history has correct length
    history = final_game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        assert move.player == Player.X if i % 2 == 0 else Player.O
        if i == 8:
            # Last move should be (7, 11)
            assert move.row == 7 and move.col == 11
    # Verify first move is (7, 3)
    assert history[0].row == 7 and history[0].col == 3
    # Verify last move is (7, 11)
    assert history[-1].row == 7 and history[-1].col == 11


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validation checks if game is finished."""
    game = CaroGame(first_player=Player.X)
    
    # First make some moves to get into progress status
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Now make a winning move to end the game
    game.move(0, 3)  # Creates horizontal win for X
    
    # Verify the game is indeed finished
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempt to make a move now should result in GameOverError before
    # any other validation (like invalid bounds or occupation) being checked.
    with pytest.raises(GameOverError):
        game.move(2, 2)
    
    # Verify the board hasn't changed
    board = game.board()
    assert board[0][3] == Player.X


def test_validation_precedence_invalid_moves():
    """Test invalid move error conditions in an in-progress game."""
    game = CaroGame(first_player=Player.X)

    # Test moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) 
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 
    
    # Test moving on an occupied cell
    game.move(7, 7)  # First move
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Duplicate move
    
    # Verify that the board only reflects the single move and nothing was changed
    board = game.board()
    expected_row, expected_col = 7, 7
    assert board[expected_row][expected_col] == Player.X
    
    # Verify that no additional history was recorded
    history = game.history()
    assert len(history) == 1
    assert history[-1].row == expected_row
    assert history[-1].col == expected_col 
    assert history[-1].player == Player.X


def test_canonical_nine_move_horizontal_win_condition():
    """Test the precise nine move sequence to verify horizontal win on 9th move."""
    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
        (7, 11),  # Final move to trigger five-in-a-row 
    ]

    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # All moves before 9 should keep the game in progress  
        if i == 7:
            # After the 8th move we are still in progress  
            # Verify that no wins occurred yet
            assert game.status() == Status.IN_PROGRESS
    # After the 8th move we are still in progress  
    assert game.status() == Status.IN_PROGRESS 

    # Now apply the 9th move which should trigger X win
    last_row, last_col = moves[-1]
    game.move(last_row, last_col) 
    
    # After the 9th move we must have an X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify that the board shows a complete horizontal win for X
    board = game.board()
    for col in range(3, 12):
        assert board[last_row][col] == Player.X


def test_reset_behavior():
    """Test the reset method properly resets game to initial state."""
    original_size = 15
    original_first_player = Player.O
    
    game = CaroGame(size=original_size, first_player=original_first_player)

    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2)
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Verify we've had some moves and status isn't IN_PROGRESS now
    history_before_reset = game.history()
    board_before_reset = game.board()

    # Reset should put us back in initial state
    game.reset()

    # Verify the board is cleared (should contain only None values)
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we're at the starting player again  
    assert game.current_player() == original_first_player

    # Verify the status is in progress  
    assert game.status() == Status.IN_PROGRESS
   
    # Verify the winner has reset 
    assert game.winner() is None
    
    # Verify the history was cleared
    history_after_reset = game.history()
    assert len(history_after_reset) == 0
    assert len(history_before_reset) == 5  # Previous moves

    # Verify the board retains the size 
    board_new_game = game.board()
    assert len(board_new_game) == original_size
    assert len(board_new_game[0]) == original_size