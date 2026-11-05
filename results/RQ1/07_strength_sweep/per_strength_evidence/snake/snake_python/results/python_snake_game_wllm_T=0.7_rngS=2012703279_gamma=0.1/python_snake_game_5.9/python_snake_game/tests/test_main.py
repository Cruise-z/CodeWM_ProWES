"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake.direction == (1, 0)  # Should start moving right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Verify initial state
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify initial state
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the snake can move correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify the head moved in the correct direction (right by default)
    expected_new_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_new_head
    assert len(snake.segments) == 2  # Should have grown by one segment


def test_snake_growth():
    """Test that the snake can grow correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original segment count
    original_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Verify the snake grew
    assert len(snake.segments) == original_length + 1


def test_food_generation():
    """Test that food can be generated at a new position."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food position
    new_position = food.generate_food([])
    
    # Position should be different
    assert new_position != original_position


def test_wall_collision_detection():
    """Test that wall collision is detected correctly."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test collision with left wall
    assert collision.check_wall_collision((-10, 100)) is True
    
    # Test collision with top wall
    assert collision.check_wall_collision((100, -10)) is True
    
    # Test collision with right wall
    assert collision.check_wall_collision((810, 100)) is True
    
    # Test collision with bottom wall
    assert collision.check_wall_collision((100, 610)) is True
    
    # Test no collision
    assert collision.check_wall_collision((100, 100)) is False


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Create segments that would cause self collision
    segments = [(100, 100), (120, 100), (140, 100), (120, 100)]  # Head collides with segment at index 3
    
    # Test collision detection
    assert collision.check_self_collision((120, 100), segments) is True
    
    # Test no collision case
    segments_no_collision = [(100, 100), (120, 100), (140, 100), (160, 100)]
    assert collision.check_self_collision((120, 100), segments_no_collision) is False


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test collision case
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    
    # Test no collision case
    assert collision.check_food_collision((100, 100), (120, 100)) is False


def test_game_over_condition():
    """Test that the game can detect game over conditions."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.display.set_mode'):
        with patch('pygame.time.Clock'):
            # Create a game instance
            game = Game()
            
            # Manually set a collision condition
            # Move snake to a position that would hit the wall
            game.snake = Snake((0, 0), segment_size=20)
            game.snake.change_direction((-1, 0))  # Move left to hit wall
            
            # Call update to trigger collision check
            game.update()
            
            # Verify game over was triggered
            assert game.game_over is True


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # Test that we can import and instantiate all modules
    try:
        game = Game()
        snake = Snake((100, 100))
        food = Food()
        collision = Collision()
        
        # All instances should be created successfully
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Basic functionality should work
        assert game.screen_width == 800
        assert snake.head == (100, 100)
        assert food.segment_size == 20
        assert collision.segment_size == 20
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed with exception: {e}")


def test_protocol_compliance():
    """Test that the implementation adheres to the protocol."""
    # Test that all required classes can be imported from the package
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test instantiation
    game = Game()
    snake = Snake((100, 100))
    food = Food()
    collision = Collision()
    
    # Verify they are the correct types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify core functionality exists
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_wall_collision')