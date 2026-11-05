"""
Protocol-level test for the Snake game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the main entry point can initialize and run the game successfully,
and that core game logic functions as expected.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_main_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Import main function from Main.py
    from Main import main
    
    # Mock sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Call main function
        result = main()
        
        # Verify that main returns "success" on successful execution
        assert result == "success"
        
        # Verify that sys.exit was called with 0 (indicating success)
        mock_exit.assert_called_once_with(0)


def test_game_initialization():
    """Test that Game can be initialized properly."""
    # Test default initialization
    game = Game()
    assert game.score == 0
    assert game.game_over == False
    assert game._grid_width == 20
    assert game._grid_height == 20
    
    # Test custom grid size initialization
    game_custom = Game(10, 15)
    assert game_custom._grid_width == 10
    assert game_custom._grid_height == 15


def test_snake_movement():
    """Test that Snake movement works correctly."""
    # Create a snake at initial position
    snake = Snake((5, 5))
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify new position
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5)]


def test_food_generation():
    """Test that Food can be generated properly."""
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test that Collision detection works correctly."""
    # Create test objects
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test no collision case
    collisions = Collision.check_collision(snake, food, 10, 10)
    assert collisions['snake_self_collision'] == False
    assert collisions['food_consumption'] == False
    assert collisions['boundary_collision'] == False
    
    # Test food consumption
    food._position = (5, 5)  # Place food at snake head
    collisions = Collision.check_collision(snake, food, 10, 10)
    assert collisions['food_consumption'] == True
    
    # Test boundary collision
    snake = Snake((-1, 5))  # Head out of bounds
    collisions = Collision.check_collision(snake, food, 10, 10)
    assert collisions['boundary_collision'] == True


def test_game_update_state():
    """Test that Game update state logic works correctly."""
    # Create game instance
    game = Game(10, 10)
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over == False
    
    # Simulate snake moving and consuming food
    # We'll directly manipulate the food position to trigger consumption
    game._food._position = (10, 10)  # Place food at a position that won't cause immediate boundary collision
    game._snake.change_direction((1, 0))  # Move right
    
    # Call update game state
    game._update_game_state()
    
    # Verify snake grew
    assert len(game._snake.segments) == 2
    
    # Verify score increased
    assert game.score == 10


def test_game_over_conditions():
    """Test that Game correctly detects game over conditions."""
    # Test self-collision
    game = Game(10, 10)
    game._snake = Snake((5, 5))
    game._snake.change_direction((1, 0))
    game._snake.move()  # Snake now has two segments
    game._snake.change_direction((-1, 0))  # Try to go back on itself
    game._snake.move()  # This should cause self-collision
    
    # Manually update game state to trigger collision check
    game._update_game_state()
    assert game.game_over == True


def test_get_game_state():
    """Test that Game correctly reports game state."""
    game = Game(10, 10)
    
    # Get initial state
    state = game.get_game_state()
    
    # Verify state contents
    assert 'snake_segments' in state
    assert 'food_position' in state
    assert 'score' in state
    assert 'game_over' in state
    
    # Verify initial values
    assert state['score'] == 0
    assert state['game_over'] == False
    assert len(state['snake_segments']) == 1
    assert len(state['food_position']) == 2