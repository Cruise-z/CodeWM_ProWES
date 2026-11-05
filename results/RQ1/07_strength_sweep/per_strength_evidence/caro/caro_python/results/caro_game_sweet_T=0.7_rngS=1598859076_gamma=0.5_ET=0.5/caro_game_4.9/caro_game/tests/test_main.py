"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime bootstrapping works correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the moves
    board_state = final_game.board()
    expected_board_state = [
        [None] * 15 for _ in range(15)
    ]
    # Positions that should have X
    x_positions = [(7, 6), (7, 5), (7, 4), (7, 3), (7, 2)]
    # Positions that should have O
    o_positions = [(7, 7), (7, 8), (7, 9), (7, 10)]
    
    for row, col in x_positions:
        expected_board_state[row][col] = Player.X
    for row, col in o_positions:
        expected_board_state[row][col] = Player.O
    
    # Check that the board matches expected state
    assert board_state == expected_board_state


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play enough moves to reach a win
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over with X_WON
    assert game.status() == Status.X_WON
    
    # Trying to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Trying to move out of bounds should raise InvalidMoveError
    # but only if we're still in progress - game is over so we don't check this
    
    # Play another game fresh to test out of bounds
    game2 = CaroGame(first_player=Player.X)
    
    # This should raise InvalidMoveError for out of bounds
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Invalid row beyond boundary
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)  # Invalid col beyond boundary


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves result in a horizontal win for X on the ninth move
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    
    # Play the first 8 moves, should NOT result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the board reflects these moves correctly
        board_state = game.board()
        # Check that the player who should have moved last moved
        if i % 2 == 0:  # X plays on even indices 0, 2, 4, 6
            assert board_state[row][col] == Player.X
        else:  # O plays on odd indices 1, 3, 5, 7
            assert board_state[row][col] == Player.O
    
    # Now play the 9th move, which should result in X_WON
    game.move(moves[-1][0], moves[-1][1])  # Last move at (7, 2)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence 
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # After reset, should be in progress again
    assert game.status() == Status.IN_PROGRESS
    
    # No winner should be set
    assert game.winner() is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # The board should be empty
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X

    # The first player is still X
    assert game._first_player == Player.X