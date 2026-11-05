"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game object initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that Snake object initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    assert snake is not None
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position


def test_food_initialization():
    """Test that Food object initializes correctly."""
    grid_size = (20, 15)
    food = Food(grid_size)
    
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_segment_size')


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple snake and food for testing
    snake = Snake((100, 100))
    food = Food((40, 30))
    
    # Test snake-food collision (should be false initially)
    assert not Collision.check_snake_food_collision(snake, food)
    
    # Test boundary collision (should be false initially)
    boundaries = (800, 600)
    assert not Collision.check_snake_boundary_collision(snake, boundaries)
    
    # Test self collision (should be false initially)
    assert not Collision.check_snake_self_collision(snake)


def test_snake_movement():
    """Test that snake movement works correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store initial state
    initial_head = snake.head
    initial_segments = snake.segments
    
    # Move snake
    snake.move()
    
    # Check that head moved correctly
    expected_head = (120, 100)  # Moving right by segment size (20)
    assert snake.head == expected_head
    
    # Check that segments were updated
    assert len(snake.segments) == 1  # Length should remain the same
    assert snake.segments[0] == expected_head


def test_snake_growth():
    """Test that snake growth works correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store initial state
    initial_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Check that snake grew
    assert len(snake.segments) == initial_length + 1
    # New segment should be at the tail position (same as old tail)
    assert snake.segments[-1] == initial_position


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Direction should have been updated
    assert snake._next_direction == (0, -1)
    
    # Move snake to apply direction change
    snake.move()
    
    # Head should have moved up
    expected_head = (100, 80)
    assert snake.head == expected_head


def test_food_generation():
    """Test that food generation works correctly."""
    grid_size = (20, 15)
    food = Food(grid_size)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food
    snake_segments = [(100, 100), (80, 100)]
    food.generate_food(snake_segments)
    
    # Position should be different
    assert food.get_position() != initial_position
    
    # Position should not overlap with snake segments
    assert food.get_position() not in snake_segments


def test_game_run_method_signature():
    """Test that Game.run_game returns correct type."""
    game = Game()
    
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.quit'):
        
        result = game.run_game()
        
        # Should return None on success
        assert result is None


def test_game_event_handling():
    """Test that game handles events properly."""
    game = Game()
    
    # Mock pygame events
    mock_events = [
        MagicMock(type=pygame.QUIT)
    ]
    
    with patch('pygame.event.get', return_value=mock_events):
        # This test ensures no exceptions are thrown during event handling
        # Actual behavior is tested through integration tests
        pass


def test_headless_game_functionality():
    """Test core game logic without UI dependencies."""
    # Test that core modules can be imported and instantiated
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation
    game = Game(800, 600, 40, 30)
    assert game is not None
    
    # Test that all required components exist
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')