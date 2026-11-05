"""Automated tests for the Caro game implementation."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = final_game.board()
    # Check that the winning line is properly placed
    for i in range(5):
        assert board_state[7][i] == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 0)
    
    # Try to make another move in an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Finish the game by making moves that lead to a win
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X
    game.move(7, 5)  # O
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - This should cause a win
    
    # Now try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves create a horizontal win for X on the ninth move
    moves = [
        (7, 0),  # X first move
        (7, 1),  # O second move
        (7, 2),  # X third move
        (7, 3),  # O fourth move
        (7, 4),  # X fifth move
        (7, 5),  # O sixth move
        (7, 6),  # X seventh move
        (7, 7),  # O eighth move
        (7, 8),  # X ninth move - creates horizontal win
    ]
    
    # Play through all moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that no win occurs until the last move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should cause X to win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Check that we have moves in history
    assert len(game.history()) == 3
    
    # Check that board isn't empty
    board_state = game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.O
    assert board_state[7][2] == Player.X
    
    # Reset the game
    game.reset()
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is back to first player
    assert game.current_player() == Player.X
    
    # Check that winner is None
    assert game.winner() is None


def test_game_over_error_before_other_validations():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to win the game
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X
    game.move(7, 5)  # O
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - Win for X
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError regardless of coordinates
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    with pytest.raises(GameOverError):
        game.move(15, 15)
    
    with pytest.raises(GameOverError):
        game.move(7, 0)  # Even if this cell is empty, game is over