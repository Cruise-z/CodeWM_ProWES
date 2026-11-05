"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # GIVEN the canonical demo is run
    final_game = run_demo()
    
    # THEN the final game state should reflect a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # AND the history should contain exactly 9 moves
    assert len(final_game.history()) == 9
    
    # AND the board should show the final layout with a horizontal win
    board_state = final_game.board()
    # X wins at position (7, 8), so positions (7, 0) through (7, 8) should have X
    for col in range(9):
        assert board_state[7][col] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # GIVEN a game that has ended
    game = CaroGame()
    # Play moves resulting in a win for X
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins here
    ]
    for row, col in moves:
        game.move(row, col)
    
    # WHEN trying to make another move after game结束
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # AND the game state has not changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    # GIVEN a fresh game state
    game = CaroGame()
    
    # WHEN making an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # AND the game state has not changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # WHEN making a move on an occupied cell
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # O tries to occupy cell (0, 0) which is already occupied
    
    # AND the game state has not changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, wins on ninth."""
    # GIVEN a fresh game state
    game = CaroGame()
    
    # Move sequence that avoids winning until the ninth move
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - would win here
    ]
    
    # play through to the 8th move inclusive
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        # At any move before 9th, state should STILL be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # play the ninth move to trigger win
    game.move(moves[8][0], moves[8][1])
    
    # At 9th move, state should now be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    
def test_reset_behavior():
    """Test that reset restores clean initial state."""
    # GIVEN a game state where 5 moves have been played 
    game = CaroGame()
    initial_moves = [
        (0, 0),  # X
        (1, 1),  # O
        (2, 2),  # X
        (3, 3),  # O
        (4, 4),  # X
    ]
    for row, col in initial_moves:
        game.move(row, col)
    
    # Store copies of before state we are comparing against later
    winner_before = game.winner()
    status_before = game.status()
    history_before = game.history()
    
    # WHEN the game is reset
    game.reset()
    
    # THEN the board should be empty and unfilled
    board_after = game.board()
    for row in board_after:
        for cell in row:
            assert cell is None 
            
    # AND the history should be empty
    assert len(game.history()) == 0
    
    # AND the winner should be None
    assert game.winner() is None
    
    # AND the status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # AND the current player should be set to first player (X)
    assert game.current_player() == Player.X
    
    # AND the initial move hasn't occurred yet:
    if history_before:
        assert (
            isinstance(history_before[0], Move) 
            and isinstance(history_before[-1], Move)
        )
    elif isinstance(
        history_before, dict
    ):  # Handle case where list isn't used -- shouldn't happen per implementation        
        try:
            # Access history for type safety in case list isn't returned correctly                        
            # Any further assumptions made after we assume what structure will work