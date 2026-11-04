"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in final_game.history():
        assert move.player == Player.X
    
    # Verify the board shows a horizontal line of X's at row 0
    board_state = final_game.board()
    for col in range(9):
        assert board_state[0][col] == Player.X
    
    # Verify remaining cells are empty
    for row in range(15):
        for col in range(15):
            if row != 0 or col >= 9:
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by Player.X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)
    
    # Try to make a move that would be invalid if game weren't over
    # (e.g. out-of-bounds) - still should raise GameOverError before checking bounds
    with pytest.raises(GameOverError):
        game.move(-1, 0)  # Out of bounds


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    # Make one valid move
    game.move(0, 0)
    
    # Try to move to the same cell (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Occupied cell
    
    # Try to move to out-of-bounds after a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves - no win should occur
    moves = [(0, i) for i in range(8)]  # (0,0) through (0,7)
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Make the 9th move that creates a horizontal line of 9 X's
    game.move(0, 8)  # This should be the winning move
    
    # Game should now be won by Player.X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were by Player.X
    for move in game.history():
        assert move.player == Player.X
    
    # Verify board shows the winning line
    board_state = game.board()
    for col in range(9):
        assert board_state[0][col] == Player.X
    
    # Verify remaining cells are empty
    for row in range(15):
        for col in range(15):
            if row != 0 or col >= 9:
                assert board_state[row][col] is None


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn now
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player should be restored
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Board should be completely empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None
    
    # Try to make another move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is raised when trying to make a move after win."""
    game = CaroGame()
    
    # Execute winning moves
    winning_moves = [(0, i) for i in range(9)]
    for row, col in winning_moves:
        game.move(row, col)
    
    # Check win condition is met
    assert game.status() == Status.X_WON
    
    # Try to make additional moves - all should fail with GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 0)
    
    with pytest.raises(GameOverError):
        game.move(1, 1)


def test_game_over_error_after_draw() -> None:
    """Test that GameOverError is raised when trying to make a move after draw."""
    game = CaroGame()
    
    # Fill the board except for one cell
    # We'll play in a way that leads to a full board
    move_counter = 0
    for row in range(15):
        for col in range(15):
            if move_counter >= 224:  # Stop just before last empty cell
                break
            if move_counter % 2 == 0:
                game.move(row, col)
            move_counter += 1
        else:
            continue
        break
    
    # Now make the final move that causes a draw
    game.move(14, 14)  # This should be the final move that makes board full
    
    # Check game is now in DRAW state
    assert game.status() == Status.DRAW
    
    # Try to make additional moves - all should fail with GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)