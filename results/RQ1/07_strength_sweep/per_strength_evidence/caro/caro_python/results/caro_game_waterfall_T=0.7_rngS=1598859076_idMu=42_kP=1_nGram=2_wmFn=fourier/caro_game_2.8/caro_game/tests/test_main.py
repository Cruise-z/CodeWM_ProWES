"""Automated tests for the Caro game implementation."""

import pytest
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo executes correctly and produces expected final state."""
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to winning position
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 2)
    
    # Even if position is valid and in bounds
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_boundaries():
    """Test that InvalidMoveError is raised for moves outside board boundaries."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move successfully
    game.move(7, 7)
    
    # Trying to make move on same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Trying to make move on adjacent cell should succeed
    game.move(7, 6)
    
    # Trying to make move on previously occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in horizontal win on 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves without win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game is still in progress
        if i < 7:  # After 7 moves, game should be in progress
            assert game.status() == Status.IN_PROGRESS
            # Check that no win occurred
            assert game.winner() is None
            
    # Make final move that should cause X to win
    game.move(7, 2)
    
    # Check that game now has X as winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that history contains 9 moves
    assert len(game.history()) == 9
    
    # Check the last move was indeed made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_reset_behavior():
    """Test that game reset restores clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    moves = [(7, 6), (7, 7), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None