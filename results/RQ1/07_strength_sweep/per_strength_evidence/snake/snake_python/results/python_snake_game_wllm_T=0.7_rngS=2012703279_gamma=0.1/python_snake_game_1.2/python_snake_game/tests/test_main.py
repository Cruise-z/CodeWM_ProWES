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
    
    # Verify basic properties are set
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify grid dimensions are calculated correctly
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify initial state
    assert snake.head == initial_position
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Starts moving right
    
    # Verify segments are stored correctly
    positions = snake.get_positions()
    assert len(positions) == 1
    assert positions[0] == initial_position


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    # Verify initial properties
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify position is generated (within bounds)
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 800  # 40 * 20
    assert 0 <= pos[1] < 600  # 30 * 20


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify initial properties
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head moved in the correct direction (right by default)
    expected_x = initial_head[0] + 20  # segment_size
    expected_y = initial_head[1]
    
    assert snake.head == (expected_x, expected_y)


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial length
    initial_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == initial_length + 1
    
    # Verify new segment was added at tail position
    positions = snake.get_positions()
    assert len(positions) == initial_length + 1
    assert positions[-1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test that Food generates food at valid positions."""
    food = Food(40, 30, 20)
    
    # Generate multiple foods to ensure they're within bounds
    for _ in range(100):
        old_position = food.get_position()
        food.generate_food()
        new_position = food.get_position()
        
        # Position should have changed
        assert old_position != new_position
        
        # New position should be within grid bounds
        assert 0 <= new_position[0] < 800  # 40 * 20
        assert 0 <= new_position[1] < 600  # 30 * 20


def test_collision_detection():
    """Test that Collision detects collisions correctly."""
    collision = Collision(40, 30, 20)
    snake = Snake((100, 100), 20)
    
    # Test food collision
    food_position = (100, 100)
    assert collision.check_collision(snake.head, food_position) is True
    
    # Test wall collision (outside bounds)
    wall_position = (-10, 100)
    assert collision.check_wall_collision(wall_position) is True
    
    # Test wall collision (inside bounds)
    safe_position = (100, 100)
    assert collision.check_wall_collision(safe_position) is False
    
    # Test self collision
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake.head, snake_segments) is False
    
    # Test self collision with head overlapping body
    snake_segments_with_collision = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(snake.head, snake_segments_with_collision) is True


def test_game_loop_integration():
    """Test integration between game components in a minimal way."""
    # Test that we can create a game and access its components
    game = Game(800, 600, 20)
    
    # Verify all components are accessible and properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify that the game can be instantiated without errors
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40
    assert game.grid_height == 30


def test_runtime_wiring():
    """Test basic runtime wiring by importing and using modules."""
    # Test that we can import all modules without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test instantiation of each class
    game = Game()
    snake = Snake((100, 100))
    food = Food(40, 30)
    collision = Collision(40, 30)
    
    # Verify all instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic functionality works
    assert game.snake is not None
    assert snake.head is not None
    assert food.get_position() is not None
    assert collision.check_collision((0, 0), (0, 0)) is True