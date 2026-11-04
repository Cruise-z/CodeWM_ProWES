"""Automated tests for the Caro game main functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Verify runtime wiring and basic behavior."""
    final_game = run_demo()
    
    # Check final status
    assert final_game.status() == Status.X_WON
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Check the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2
    
    # Check board reflects the win
    board_state = final_game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    expected_board[7][6] = Player.X
    expected_board[7][7] = Player.O
    expected_board[7][5] = Player.X
    expected_board[7][8] = Player.O
    expected_board[7][4] = Player.X
    expected_board[7][9] = Player.O
    expected_board[7][3] = Player.X
    expected_board[7][10] = Player.O
    expected_board[7][2] = Player.X
    assert board_state == expected_board
    

def test_validation_precedence() -> None:
    """Verify validation order: GameOverError before any other checks."""
    game = run_demo()
    
    # After game ends, trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating new game and making invalid move (occupied cell)  
    new_game = CaroGame()
    
    # Make a valid first move  
    new_game.move(7, 7)
    # Now try to make move on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 7)
    
    # Make another valid move  
    new_game.move(7, 6)
    # Now try out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in X winning on ninth move."""
    # Play first eight moves
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10),  # O eighth
    ]
    for row, col in moves:
        game.move(row, col)
        # Check that we're still in progress after each move except the last
        if len(game.history()) < 8:
            assert game.status() == Status.IN_PROGRESS
    
    # Check that ninth move (at (7,2) completes a line of 5 for X)  
    game.move(7, 2)
    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check the history has exactly 9 elements
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Verify reset behavior correctly reinitializes game state."""
    # Run the demo to get a terminal state
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check board is clean 
    board_state = final_game.board()
    expected_clean = [[None] * 15 for _ in range(15)]
    assert board_state == expected_clean
    
    # Check history cleared
    assert len(final_game.history()) == 0
    
    # Check game state reset
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert final_game.current_player() == Player.X  # First player
    
    # Make a move on the reset game to check everything works
    final_game.move(7, 7)
    assert len(final_game.history()) == 1
    assert final_game.status() == Status.IN_PROGRESS