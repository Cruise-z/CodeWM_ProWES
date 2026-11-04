"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][2] == Player.X  # Last move was at (7, 2)
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.X
    assert board_state[7][8] == Player.X
    assert board_state[7][9] == Player.X
    assert board_state[7][10] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Win the game first
    game.move(7, 5)  # X move 1
    game.move(7, 6)  # O move 1
    game.move(7, 7)  # X move 2
    game.move(7, 8)  # O move 2
    game.move(7, 9)  # X move 3
    game.move(7, 4)  # O move 3
    game.move(7, 3)  # X move 4
    game.move(7, 10)  # O move 4
    game.move(7, 2)  # X move 5 - completes horizontal line of 5
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside the board (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board (col 15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to make a move outside the board (row 15)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Execute moves one by one and verify state progression
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 4),  # O move 3
        (7, 3),  # X move 4
        (7, 10), # O move 4
        (7, 2),  # X move 5 - completes horizontal line of 5
    ]
    
    # After 8 moves, game should still be in progress
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # The ninth move should result in a win
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset clears the board and restores initial state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 5)
    game.move(7, 6)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None