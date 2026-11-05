"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved in the correct direction (right by default)
    new_head = snake.get_head_position()
    assert new_head == (120, 100)
    
    # Verify all segments are updated
    segments = snake.get_all_segments()
    assert len(segments) == 1
    assert segments[0] == (120, 100)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial segments count
    initial_length = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that snake grew by one segment
    new_length = len(snake.get_all_segments())
    assert new_length == initial_length + 1
    
    # Verify the new segment was added at the tail
    tail = snake.get_all_segments()[-1]
    assert tail == (100, 100)


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Generate new food position
    food.generate_food()
    
    # Check that food has a valid position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] >= 0
    assert position[1] >= 0
    assert position[0] < food.screen_width
    assert position[1] < food.screen_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    collision = Collision()
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food()
    
    # Test snake-food collision (should be false initially)
    food.position = (100, 100)  # Place food at snake head
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Test boundary collision (should be false initially)
    snake.segments = [(50, 50)]  # Move snake inside bounds
    assert collision.check_snake_boundary_collision(snake) is False
    
    # Test self collision (should be false initially)
    assert collision.check_snake_self_collision(snake) is False


def test_runtime_wiring():
    """Test that the main runtime components can be wired together."""
    # This test verifies that we can create and use all components
    # without import errors or instantiation issues
    
    # Create all components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they can be instantiated
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify they have the expected methods
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_snake_food_collision')
    
    # Verify basic functionality works
    snake.move()
    food.generate_food()
    collision.check_snake_boundary_collision(snake)
    
    # Verify no exceptions were raised during basic operations
    assert True  # If we reach here, no exceptions occurred