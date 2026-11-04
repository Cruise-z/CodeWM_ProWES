"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X at (7, 9)
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 9
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame()
    moves = [
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X
        (8, 7),  # O
        (7, 8),  # X
        (8, 8),  # O
        (7, 9),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still fail due to GameOverError
    # Create a new game to test this
    game2 = CaroGame()
    # Make one valid move
    game2.move(0, 0)
    # Now try to move on an occupied cell - this would normally raise InvalidMoveError
    # But since the game is over, GameOverError should be raised first
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal win works as expected."""
    # Create a new game
    game = CaroGame()
    
    # Make the first eight moves
    moves = [
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X
        (8, 7),  # O
        (7, 8),  # X
        (8, 8),  # O
    ]
    
    # These moves should not result in a win
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # The ninth move should result in a win
    game.move(7, 9)  # X wins
    
    # Verify that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create and play a game
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None