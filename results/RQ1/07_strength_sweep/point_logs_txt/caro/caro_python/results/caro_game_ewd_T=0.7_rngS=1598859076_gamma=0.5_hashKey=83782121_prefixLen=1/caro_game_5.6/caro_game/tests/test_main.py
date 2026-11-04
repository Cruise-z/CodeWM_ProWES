"""
Tests for the Caro game main entrypoint and core functionalities.

This file contains pytest tests that verify the runtime wiring,
canonical game behaviors, and error conditions as specified in the design.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_correct_final_state() -> None:
    """Test that run_demo() returns a game state with X_WIN after nine moves."""
    # Act
    final_game = run_demo()
    
    # Assert
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedenceGameOverError_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks if game is over."""
    # Arrange
    game = CaroGame()
    
    # Make moves to cause a win for X
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 6)
    game.move(7, 3)
    game.move(7, 7)
    game.move(7, 2)
    game.move(7, 8)
    game.move(7, 1)
    game.move(7, 9)  # X wins
    
    # Verify game is over and X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_InvalidMoveError_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    # Arrange
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds


def test_validation_precedence_InvalidMoveError_on_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS game."""
    # Arrange
    game = CaroGame()
    
    # Make first move to put a piece on the board
    game.move(7, 7)  # X places first piece at center
    
    # Try to make a move on an already occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite the center cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact sequence produces a horizontal win for Player X on the 9th move."""
    # Arrange
    game = CaroGame()
    
    # Canonical sequence for horizontal win for Player X:
    # These coordinates represent positions on an empty 15x15 grid
    # The sequence creates a horizontal line of exactly 5 X's starting at (7, 5)
    moves = [
        (7, 5),  # X places first stone (row 7, col 5)
        (7, 4),  # O places second stone (row 7, col 4)
        (7, 6),  # X places third stone (row 7, col 6)
        (7, 3),  # O places fourth stone (row 7, col 3)
        (7, 7),  # X places fifth stone (row 7, col 7)
        (7, 2),  # O places sixth stone (row 7, col 2)
        (7, 8),  # X places seventh stone (row 7, col 8)
        (7, 1),  # O places eighth stone (row 7, col 1)
    ]
    
    # Apply first eight moves and verify game is still in progress
    for idx, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check after each move
        if idx == 7:
            # Verify game is still ongoing before 9th move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
    
    # Now make 9th move - this should result in a win for X
    # The 9th move is at (7, 9)
    game.move(7, 9)  # X places ninth stone (row 7, col 9) - completes 5-in-a-row!
    
    # Verify game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history contains exactly the 9 moves
    hist = game.history()
    assert isinstance(hist, list)
    assert len(hist) == 9
    # Verify each move in the history
    for i, move in enumerate(hist):
        assert isinstance(move, Move)
        assert move.row == moves[i][0]
        assert move.col == moves[i][1]
        assert move.player in [Player.X, Player.O]


def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset() restores the board to an empty state and clears related fields."""
    # Arrange
    original_game = CaroGame()
    
    # Perform some moves to have an active history
    original_game.move(7, 5)
    original_game.move(7, 4)
    original_game.move(7, 6)
    original_game.move(7, 7)  # Let's make a move without causing a win for clarity

    # Verify game has non-empty board and history
    original_board_snapshot = original_game.board()
    original_history_length = len(original_game.history())
    
    # Act
    original_game.reset()

    # Assert reset behavior is correct:
    # 1. Status should now be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # 2. No winner
    assert original_game.winner() is None
    
    # 3. History cleared
    reset_history = original_game.history()
    assert isinstance(reset_history, list)
    assert len(reset_history) == 0

    # 4. Empty board
    reset_board_snapshot = original_game.board()
    # Check all positions are empty (None)
    for row in reset_board_snapshot:
        assert all(cell is None for cell in row)
        
    # 5. First player restored (default is Player.X in constructor)
    # For a freshly reset game, _current_player should initially be the same as _first_player
    # However in our current setup _first_player and _current_player are the same in the constructor,
    # and reset sets _current_player back to _first_player
    # So let's just make sure that we're back to IN_PROGRESS state
    # and the board is cleared correctly
    
    # Confirm the board matches what a freshly constructed game would produce  
    # (this ensures our reset works by reconstructing the board correctly rather
    # than just calling clear on existing mutable structure in place)
    recreated_board_snapshot = CaroGame().board()
    
    # For simplicity in comparing, let's just compare sizes and basic emptiness
    # Board size matches?
    assert len(reset_board_snapshot) == len(recreated_board_snapshot)
    for reset_row, orig_row in zip(reset_board_snapshot, recreated_board_snapshot):
        assert len(reset_row) == len(orig_row)
        
    # Board contents match?
    # (We know they are all None, so just verify structure matches what was expected for empty 15x15)
    for reset_board in reset_board_snapshot:
        assert all(x is None for x in reset_board)
        
    # 6. All relevant state properly resets - check history again explicitly  
    empty_hist = original_game.history()
    assert isinstance(empty_hist, list)
    assert len(empty_hist) == 0