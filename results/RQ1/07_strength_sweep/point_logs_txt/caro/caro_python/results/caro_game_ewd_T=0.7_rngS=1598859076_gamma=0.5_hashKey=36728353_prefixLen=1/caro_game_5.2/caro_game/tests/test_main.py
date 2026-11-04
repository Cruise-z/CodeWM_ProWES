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
        game.move(-1, 0)  # Invalid: row too low
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid: col too low
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid: row too high
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid: col too high

    # Test moving on an occupied space
    game.move(7, 7)  # First player
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid: space already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the precise nine-move scenario that creates a horizontal win for X."""
    game = CaroGame(first_player=Player.X)

    # Execute first 8 moves
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Verify that no wins occurred yet (should still be in progress after move 8)
    assert game.status() == Status.IN_PROGRESS
    expected_history_length = 8
    assert len(game.history()) == expected_history_length
    board = game.board()
    expected_row = 7
    for col in range(3, 11):  
        assert board[expected_row][col] == Player.X

    # Execute final move to trigger X win
    last_col = 11
    game.move(expected_row, last_col)  
    
    # Verify that game is won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the board shows a complete horizontal win for X at row 7
    for col in range(3, 12):
        assert board[expected_row][col] == Player.X
    
    assert len(game.history()) == 9  # All 9 moves should be in history


def test_reset_behavior():
    """Test the reset functionality to restore the board to initial state."""
    original_size = 15
    original_first_player = Player.X

    game = CaroGame(size=original_size, first_player=original_first_player)

    # Fill up the board with moves
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the board shows some moves
    board = game.board()
    for col in range(5):
        assert board[0][col] == Player.X
    
    # Reset
    game.reset()

    # After reset the board should be empty
    reset_board = game.board()
    for row in range(original_size):
        for col in range(original_size):
            assert reset_board[row][col] is None
    
    # Verify the history was cleared
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Current player should be restored
    assert game.current_player() == original_first_player

    # Create another instance and try resetting with a different initial state
    second_game = CaroGame(size=9, first_player=Player.O)
    second_moves = [(0, 0)] 
    for row, col in second_moves:
        second_game.move(row, col)
    
    second_game.reset()  # Reset should restore size and first_player properly
    reset_second_board = second_game.board()

    for row in range(9):
        for col in range(9):
            assert reset_second_board[row][col] is None
    
    # Verify the status and winner are cleaned properly
    assert second_game.status() == Status.IN_PROGRESS
    assert second_game.winner() is None
    
    # Verify first_player was restored
    assert second_game.current_player() == Player.O