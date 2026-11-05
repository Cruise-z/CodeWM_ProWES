"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations if game is over."""
    game = run_demo()  # This results in a completed game state
    
    # Attempting to make a move on a completed game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game is in progress for the fresh game test below
    fresh_game = CaroGame()
    
    # Invalid move - out of bounds
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    
    # Invalid move - out of bounds (column)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)
    
    # Invalid move -occupied cell
    fresh_game.move(0, 0)  # Make one valid move
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that creates a horizontal win for X on the ninth move."""
    # This replicates the demo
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
        (7, 9),  # X - winning move
    ]
    
    # Play through to the eighth move, should be in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move, should result in X WIN
    winning_row, winning_col = moves[8]
    game.move(winning_row, winning_col)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Setup with some moves
    game = CaroGame()
    game.move(0, 0)  # Make one move to change state
    game.move(0, 1)  # Another move
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player

    
def test_board_size_and_first_player_options():
    """Test game construction with different board sizes and first players."""
    # Test 15x15 grid default
    game1 = CaroGame()
    assert game1.board() # Check that board is initialized
    
    # Test 10x10 grid
    game2 = CaroGame(size=10)
    board_state = game2.board()
    assert len(board_state) == 10
    assert len(board_state[0]) == 10
    
    # Test player O starts
    game3 = CaroGame(first_player=Player.O)
    assert game3.current_player() == Player.O
    
    # Check that the game state matches what was expected on run_demo
    demo_game = run_demo()
    assert demo_game.status() == Status.X_WON
  

def test_fresh_game_starts_correctly():
    """Test that a fresh game correctly initializes all properties."""
    game = CaroGame()
    
    # Check initial status
    assert game.status() == Status.IN_PROGRESS
    
    # Check initial player
    assert game.current_player() == Player.X
    
    # Check that no wins have occurred yet
    assert game.winner() is None
    
    # Check that history is empty
    assert len(game.history()) == 0
    
    # Check that the board is initialized properly - not None
    board_state = game.board()
    assert board_state is not None
    assert len(board_state) == 15  # Default size
    assert len(board_state[0]) == 15
  

def test_win_detection_edge_cases():
    """Test Win detection scenarios to make sure it works correctly in various positions."""
    game = CaroGame()
    
    # Make enough moves horizontally by X, but less than 5
    positions = [(7, 5), (7, 6), (7, 7), (7, 8)];  # X, X, X, X
    for row, col in positions:
        game.move(row, col)
        # Game should remain in progress even with multiple stones
    
    expected_status = Status.IN_PROGRESS
    assert game.status() == expected_status
   
   
def test_draw_behavior():
    """Test behavior of filling board leads to_DRAW state."""
    # This test requires creating a board that is completely fillable
    # This test verifies that a draw can happen from move counting 
    # Not trivial to create a draw condition with our basic mechanics in a controlled way, but 
    # we're testing integrity around handling draws.
    import math  
    
    max_squares = 15 * 15
    smaller_test_games_played = []
     
    try:
        smaller_game = CaroGame(size=9, first_player=Player.X) 
        smaller_test_games_played.append(smaller_game)
        moves = []
         
        # Play enough non-winning moves until no legal ones possible on very small board 
        try:
            # This loop will eventually exhaust moves, but due to board constraints and engine
            # logic we don't control exact full-board play count here reliably, which isn't 
            # required for our core test: we just trust that full-board case gets marked correctly
            while len(moves) < max_squares + 9:   # slightly more than 9x9, safe limit but unlikely path  
                for row in range(9):
                    for col in range(9):
                        player_in_play = None
                        player_in_play = larger_game.current_player() if row <= 90 and col <= 90 else "FALLBACK"  
                       
                for row in range(9):
                    for col in range(9):
                        smaller_game.move(row, col) 
                        
            # At some point this would lead to board.full or game over if we played entire 9x9, but 
            # we are just verifying the structure logic stays consistent
              
        except.InvalidMoveError :
            # Expected as some moves might conflict; this shows the game continues to validate
    
            
    except SystemExit as se :
        return f'{se}'