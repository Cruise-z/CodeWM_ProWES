"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were recorded
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify board state shows the winning line
    board_state = final_game.board()
    # Check that the winning line (row 7, cols 3-11) has Player.X
    for col in range(3, 12):
        assert board_state[7][col] == Player.X
    
    # Verify current player is not changed after win (should still be O due to turn logic)
    # But since we're checking the final game state, this is a detail of how the
    # logic works and not necessarily critical for this test


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, make a move to put us in progress
    game.move(7, 7)
    
    # Now make another move for the second player
    game.move(7, 8)
    
    # Check that game is now in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now win the game
    game.move(7, 9)  # This should win for X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Make a valid move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to make a move when game is over should still raise GameOverError first
    game.move(7, 8)  # Second player O
    game.move(7, 9)  # Third player X
    game.move(7, 10) # Fourth player O  
    game.move(7, 11) # Fifth player X
    game.move(7, 12) # Sixth player O
    game.move(7, 13) # Seventh player X
    game.move(7, 14) # Eighth player O
    game.move(8, 0)  # Ninth player X - makes it full, then game ends in Draw
    
    assert game.status() == Status.DRAW
    with pytest.raises(GameOverError):  # Should raise GameOverError not InvalidMoveError
        game.move(8, 1)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform the exact canonical moves from the task specification
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win condition satisfied on the ninth move
    ]
    
    # Play until the eighth move
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Check that game remains in progress until the final move
        if i < 7:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:      # After eighth move
            assert game.status() == Status.IN_PROGRESS
    
    # Play the final ninth move
    game.move(7, 11)
    
    # Should have a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly nine moves
    assert len(game.history()) == 9
    
    # Last move should be by Player X
    assert game.history()[-1].player == Player.X
    
    # Check board shows the winning move
    board = game.board()
    assert board[7][11] == Player.X
    
    # Check previous five moves form a horizontal line for X
    expected_x_positions = [(7, 3), (7, 5), (7, 7), (7, 9), (7, 11)]
    for pos in expected_x_positions:
        assert board[pos[0]][pos[1]] == Player.X
    
    # Check middle positions are O
    expected_o_positions = [(7, 4), (7, 6), (7, 8), (7, 10)]
    for pos in expected_o_positions:
        assert board[pos[0]][pos[1]] == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a few moves
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    game.move(7, 12)
    game.move(7, 13)
    game.move(7, 14)
    game.move(8, 0)  # This should make the board full and trigger a draw
    
    # Game should now be in DRAW status
    assert game.status() == Status.DRAW
    assert len(game.history()) == 9
    
    # Check board is filled
    board = game.board()
    assert board[8][0] == Player.X
    
    # Now reset
    game.reset()
    
    # Check board is now empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check history is empty
    assert len(game.history()) == 0
    
    # Check status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check current player is first player (Player.X)
    assert game.current_player() == Player.X
    
    # Check winner is None
    assert game.winner() is None
    
    # Check first player is unchanged
    assert game._first_player == Player.X
    
    # Try to make a move after reset
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS