"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and produces expected outcome."""
    # Run the demo as defined in Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10
    
    # Verify board reflects the final state
    board_state = final_game.board()
    assert board_state[7][10] == Player.X  # X wins here
    
    # Verify game cannot be continued after win
    with pytest.raises(GameOverError):
        final_game.move(0, 0)


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a move to put the game in progress
    game.move(7, 7)
    
    # Now win the game
    game.move(7, 6)  # O places at (7,6)
    game.move(7, 8)  # X places at (7,8)
    game.move(7, 5)  # O places at (7,5)
    game.move(7, 9)  # X places at (7,9)
    game.move(7, 4)  # O places at (7,4)  
    game.move(7, 10)  # X places at (7,10) - This should result in X winning
    game.move(7, 3)  # O places at (7,3)
    game.move(7, 11)  # X places at (7,11) - This should result in X winning
    game.move(7, 2)  # O places at (7,2)
    game.move(7, 12)  # X places at (7,12) - This should result in X winning
    
    # After the game ends, trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the position is out of bounds, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(-1, -1)
    
    # Even if the position is occupied, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves that don't cause a win
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 5),  # O places at (7,5)
        (7, 7),  # X places at (7,7)
        (7, 4),  # O places at (7,4)
        (7, 8),  # X places at (7,8)
        (7, 3),  # O places at (7,3)
        (7, 9),  # X places at (7,9)
        (7, 2),  # O places at (7,2)
    ]
    
    # Make first eight moves and verify no win yet
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 10)  # X places at (7,10) - This should result in X winning
    
    # Check that X is declared the winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Check that the last move was indeed made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10
    

def test_reset_behavior():
    """Test that reset() properly reinitializes the game to a clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    moves = [(7, 6), (7, 5), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed from initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first, O's turn now
    assert len(game.history()) > 0
    
    # Reset the game
    game.reset()
    
    # Verify all elements are back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Reset should restore first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_moves_raise_correct_errors():
    """Test that out-of-bounds and occupied cell moves correctly raise InvalidMoveError."""
    game = CaroGame()
    
    # Trying to move outside the board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Make a valid move first to get into IN_PROGRESS state
    game.move(7, 7)
    
    # Trying to move to an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
    
    # Make another valid move
    game.move(7, 6)
    
    # Trying to move outside bounds should still raise InvalidMoveError even after valid moves
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Outside bounds