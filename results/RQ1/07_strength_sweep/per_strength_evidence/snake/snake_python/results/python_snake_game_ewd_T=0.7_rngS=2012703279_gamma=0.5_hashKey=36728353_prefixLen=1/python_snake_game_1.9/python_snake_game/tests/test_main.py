"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_segment_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify that the snake has the expected attributes
    assert hasattr(snake, '_segment_size')
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    
    # Verify initial state
    assert snake.get_head_position() == initial_position
    assert snake.get_segments() == [initial_position]
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Verify that the food has the expected attributes
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_segment_size')
    assert hasattr(food, '_position')
    assert hasattr(food, '_generated')
    
    # Verify initial state
    assert food._grid_width == grid_width
    assert food._grid_height == grid_height
    assert food._segment_size == segment_size
    assert food._generated == False


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Verify that the collision detector has the expected attributes
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')
    assert hasattr(collision, '_segment_size')
    
    # Verify initial state
    assert collision._grid_width == grid_width
    assert collision._grid_height == grid_height
    assert collision._segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original direction
    original_direction = snake._direction
    
    # Move the snake
    snake.move()
    
    # Verify that the head position changed according to direction
    expected_new_head = (
        initial_position[0] + original_direction[0] * snake._segment_size,
        initial_position[1] + original_direction[1] * snake._segment_size
    )
    
    assert snake.get_head_position() == expected_new_head
    # The old head position should now be at the tail
    assert len(snake.get_segments()) == 1
    assert snake.get_segments()[0] == expected_new_head


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original segments count
    original_length = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Verify that the snake grew by one segment
    assert len(snake.get_segments()) == original_length + 1
    # The new segment should be at the tail position (which was the last segment before growth)
    assert snake.get_segments()[-1] == initial_position


def test_food_generation():
    """Test that food can be generated at a new position."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Initially, food should not be generated
    assert food.is_generated() == False
    
    # Generate food
    food.generate_food()
    
    # Verify that food is now generated
    assert food.is_generated() == True
    
    # Verify that the position is within valid bounds
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % segment_size == 0  # Position should align to grid
    assert pos[1] % segment_size == 0  # Position should align to grid
    assert 0 <= pos[0] < grid_width * segment_size
    assert 0 <= pos[1] < grid_height * segment_size


def test_collision_detection():
    """Test that collision detection works correctly."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    
    result = collision.check_food_collision(snake_segments, food_position)
    assert result == True
    
    # Test wall collision - head outside grid
    head_position = (-10, 100)
    result = collision.check_wall_collision(head_position)
    assert result == True
    
    # Test wall collision - head inside grid
    head_position = (100, 100)
    result = collision.check_wall_collision(head_position)
    assert result == False
    
    # Test self collision
    snake_segments = [(100, 100), (120, 100), (140, 100), (100, 100)]  # Head collides with itself
    result = collision.check_self_collision(snake_segments)
    assert result == True


def test_runtime_wiring():
    """Test basic runtime wiring by creating instances of all core modules."""
    # These imports should work without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances of all core classes
    game = Game()
    snake = Snake((100, 100))
    food = Food(40, 30, 20)
    collision = Collision(40, 30, 20)
    
    # Verify that all objects were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the objects have correct methods
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(snake, 'change_direction')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_food_collision')
    assert hasattr(collision, 'check_wall_collision')
    assert hasattr(collision, 'check_self_collision')