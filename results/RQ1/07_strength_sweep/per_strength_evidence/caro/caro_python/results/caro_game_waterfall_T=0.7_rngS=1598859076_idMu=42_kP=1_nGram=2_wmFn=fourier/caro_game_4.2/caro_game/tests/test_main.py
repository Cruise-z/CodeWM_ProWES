"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime bootstraps correctly and produces expected outcome."""
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify game board reflects the correct moves
    board = final_game.board()
    
    # Check that winning move was actually placed
    winning_move = Move(6, 3, Player.X)
    assert board[6][3] == Player.X
    
    # Check some other moves to ensure history accumulation
    history = final_game.history()
    assert len(history) == 9
    
    # Check the first few moves in history
    assert history[0] == Move(7, 2, Player.X)
    assert history[1] == Move(7, 1, Player.O)
    assert history[2] == Move(7, 3, Player.X)
    assert history[3] == Move(7, 0, Player.O)
    assert history[4] == Move(7, 4, Player.X)
    assert history[5] == Move(6, 2, Player.O)
    assert history[6] == Move(6, 1, Player.X)
    assert history[7] == Move(6, 0, Player.O)
    assert history[8] == Move(6, 3, Player.X)


def test_validation_precedence() -> None:
    """Test that validation order works correctly (GameOverError before others)."""
    # First run the demo to get a completed game
    final_game = run_demo()
    
    # Attempting to make a move on a completed game raises GameOverError
    with pytest.raises(GameOverError):
        final_game.move(0, 0)
    
    # Make a new game to check out-of-bounds error
    new_game = CaroGame()
    
    # Trying to place outside bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)  # exceeds bounds
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 15)  # exceeds bounds
        

def test_invalid_moves_occupied_cells() -> None:
    """Test that placing a move on an occupied cell raises InvalidMoveError."""
    new_game = CaroGame()
    
    # Make first move successfully
    new_game.move(7, 7)
    assert new_game.current_player() == Player.O
    
    # Trying to place on an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 7)  # Same cell again
        

def test_canonical_nine_move_horizontal_win() -> None:
    """Verify that the canonical nine-move sequence results in a horizontal win."""
    # Set up game exactly as in Main.py
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 2),  # X places first stone
        (7, 1),  # O places second stone
        (7, 3),  # X places third stone
        (7, 0),  # O places fourth stone
        (7, 4),  # X places fifth stone
        (6, 2),  # O places sixth stone
        (6, 1),  # X places seventh stone
        (6, 0),  # O places eighth stone
        (6, 3),  # X places ninth stone - achieves horizontal win
    ]
    
    # Play first eight moves and verify no win yet
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        if game.status() == Status.X_WON or game.status() == Status.O_WON:
            # If a win occurred before the ninth move it would be unexpected  
            raise AssertionError("Win detected before ninth move!")
        if game.status() == Status.DRAW:
            # If a draw occurred before the ninth move it would be unexpected  
            raise AssertionError("Draw detected before ninth move!")
        
    # Now play the winning ninth move and verify win state
    last_row, last_col = moves[-1]
    game.move(last_row, last_col)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Additionally check the history has 9 entries
    hist = game.history()
    assert len(hist) == 9


def test_reset_behavior() -> None:
    """Verify that reset() restores clean state."""
    # Run the demo to get a completed game
    final_game = run_demo()
    
    # Reset should return to initial conditions
    final_game.reset()
    
    # Check board grid is all None
    board = final_game.board()
    board_size = len(board)
    empty_cells = sum(1 for row in board for cell in row if cell is None)
    total_cells = board_size * board_size
    assert empty_cells == total_cells
    
    # Check history cleared
    hist = final_game.history()
    assert len(hist) == 0
    
    # Check status back to IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check winner reset
    assert final_game.winner() is None
    
    # Check player turned back to first player (X)
    assert final_game.current_player() == Player.X
    
    # Check that we can now start making moves
    final_game.move(7, 7)
    assert final_game.current_player() == Player.O