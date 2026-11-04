"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are working correctly. It verifies that the game components can be
imported and instantiated properly, and that core game logic functions
as expected.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all game modules can be imported successfully."""
    # This test ensures the imports work as expected
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1


def test_snake_movement():
    """Test that Snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment size to the right
    expected_head = (120, 100)
    assert snake.head == expected_head
    assert len(snake.segments) == 1  # Length should remain the same


def test_snake_growth():
    """Test that Snake grows correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Record initial state
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by one
    assert len(snake.segments) == initial_length + 1
    # Tail should be at the same position as the old tail
    assert snake.segments[-1] == (100, 100)


def test_snake_direction_change():
    """Test that Snake changes direction correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    # Food position should be within screen boundaries
    assert 0 <= food.position[0] <= 780  # 800 - 20
    assert 0 <= food.position[1] <= 580  # 600 - 20


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food()
    original_position = food.position
    
    # Generate new food position
    food.generate_food()
    
    # Position should have changed
    assert food.position != original_position


def test_collision_detection():
    """Test that Collision detects food collision correctly."""
    collision = Collision()
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    
    # Collision should occur
    assert collision.check_collision(snake_segments, food_position) is True
    
    # No collision when positions don't match
    food_position = (120, 100)
    assert collision.check_collision(snake_segments, food_position) is False


def test_self_collision_detection():
    """Test that Collision detects self-collision correctly."""
    collision = Collision()
    
    # No self-collision when snake has only one segment
    snake_segments = [(100, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # No self-collision when head doesn't collide with body
    snake_segments = [(100, 100), (80, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # Self-collision when head collides with body
    snake_segments = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(snake_segments) is True


def test_game_initialization():
    """Test that Game can be initialized."""
    game = Game()
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._initial_speed == 10
    assert game._score == 0
    assert game._game_over is False


def test_basic_runtime_wiring():
    """Test basic runtime wiring by importing and instantiating all components."""
    # Import and create instances of all core components
    snake = Snake()
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify they're all created successfully
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)
    
    # Verify basic functionality works
    assert len(snake.segments) == 1
    assert 0 <= food.position[0] <= 780
    assert collision.check_collision(snake.segments, food.position) is False