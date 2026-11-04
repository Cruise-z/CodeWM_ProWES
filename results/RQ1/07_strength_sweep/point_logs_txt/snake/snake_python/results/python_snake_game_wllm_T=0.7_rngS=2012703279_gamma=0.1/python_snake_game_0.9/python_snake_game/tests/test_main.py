"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial position and direction
    assert snake.head == initial_position
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Start moving right
    
    # Verify segments are initialized correctly
    expected_segments = [initial_position]
    assert snake.get_positions() == expected_segments


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify attributes are set correctly
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify position is generated (within bounds)
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Should be multiple of segment size
    assert pos[1] % 20 == 0  # Should be multiple of segment size


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify attributes are set correctly
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment size in the current direction (right)
    expected_new_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that the Snake grows correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original length
    original_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by 1
    assert snake.length == original_length + 1
    
    # Tail should be at the same position as the old tail
    tail = snake.get_positions()[-1]
    assert tail == initial_position


def test_food_generation():
    """Test that Food generates new positions correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # New position should be different (though not guaranteed, very likely)
    new_position = food.get_position()
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert new_position[0] % 20 == 0  # Should be multiple of segment size
    assert new_position[1] % 20 == 0  # Should be multiple of segment size


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test non-collision
    food_position = (60, 60)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test wall collision - inside bounds
    snake_head = (40, 40)
    assert collision.check_wall_collision(snake_head) is False
    
    # Test wall collision - outside bounds (left)
    snake_head = (-20, 40)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test wall collision - outside bounds (top)
    snake_head = (40, -20)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test wall collision - outside bounds (right)
    snake_head = (800, 40)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test wall collision - outside bounds (bottom)
    snake_head = (40, 600)
    assert collision.check_wall_collision(snake_head) is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running game components."""
    # Test that we can create all components without errors
    game = Game()
    snake = Snake((100, 100))
    food = Food(40, 30)
    collision = Collision(40, 30)
    
    # Verify all components were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify that the components are properly connected
    # (This is a basic check that they're all the right types)
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_main_function_importable():
    """Test that the main module can be imported without errors."""
    # This test ensures that the main module structure is correct
    # and that imports work properly
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        pytest.fail("Could not import main function from Main module")


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Create a simple game instance
    game = Game()
    
    # Test that game starts with game_over=False
    assert game.game_over is False
    
    # Test that score starts at 0
    assert game.score == 0
    
    # Test that snake starts with one segment
    assert game.snake.length == 1
    
    # Test that food position is valid
    food_pos = game.food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    assert food_pos[0] >= 0
    assert food_pos[1] >= 0
    assert food_pos[0] < game.screen_width
    assert food_pos[1] < game.screen_height