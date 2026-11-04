"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to end the game
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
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


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal X win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win on ninth move
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    # Check that game is in progress before the first move
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Play through each move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check we're still in progress until the last move
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # On last move, should have a win
            assert game.status() == Status.X_WON
            
            # Check that the history contains exactly 9 moves
            assert len(game.history()) == 9
            
            # Check that the last move in history matches the final move
            last_move = game.history()[-1]
            assert last_move.row == row
            assert last_move.col == col
            assert last_move.player == Player.X


def test_reset_behavior():
    """Test the reset functionality restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    
    # Verify board isn't empty and has some moves
    board_snapshot = game.board()
    assert board_snapshot[7][3] == Player.X
    assert board_snapshot[8][3] == Player.O
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Play a new game
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O