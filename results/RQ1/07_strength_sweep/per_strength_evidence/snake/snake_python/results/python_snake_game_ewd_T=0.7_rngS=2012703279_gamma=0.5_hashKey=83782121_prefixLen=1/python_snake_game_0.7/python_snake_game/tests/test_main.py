"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together correctly without requiring a graphical environment.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # These imports are already tested by the test runner setup,
    # but we verify they're accessible
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)
    assert snake.grow_pending == 0


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    snake = Snake()
    initial_position = snake.get_head_position()
    
    # Move the snake
    snake.move()
    new_position = snake.get_head_position()
    
    # Verify the snake moved one segment to the right
    assert new_position == (initial_position[0] + 20, initial_position[1])


def test_snake_growth():
    """Test that Snake grows when instructed to grow."""
    snake = Snake()
    initial_length = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    snake.move()  # Move to apply growth
    
    # Verify the snake grew by one segment
    assert len(snake.get_all_segments()) == initial_length + 1


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    assert food.is_eaten is True


def test_food_generation():
    """Test that Food generates a valid position."""
    food = Food()
    food.generate_food()
    
    # Verify food was generated (no longer marked as eaten)
    assert food.is_eaten is False
    
    # Verify position is within bounds and aligned to grid
    pos = food.get_position()
    assert 0 <= pos[0] < 800
    assert 0 <= pos[1] < 600
    assert pos[0] % 20 == 0
    assert pos[1] % 20 == 0


def test_collision_initialization():
    """Test that Collision can be initialized with default values."""
    collision = Collision()
    assert collision.segment_size == 20
    assert collision.screen_width == 800
    assert collision.screen_height == 600


def test_collision_detection_no_collision():
    """Test collision detection when there's no collision."""
    collision = Collision()
    snake_head = (100, 100)
    food_position = (200, 200)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_segments)
    assert result == "none"


def test_collision_detection_with_food():
    """Test collision detection when snake head touches food."""
    collision = Collision()
    snake_head = (100, 100)
    food_position = (100, 100)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_segments)
    assert result == "food"


def test_collision_detection_with_wall():
    """Test collision detection when snake head hits wall."""
    collision = Collision()
    snake_head = (-10, 100)
    food_position = (200, 200)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_segments)
    assert result == "wall"


def test_collision_detection_with_self():
    """Test collision detection when snake head hits itself."""
    collision = Collision()
    snake_head = (100, 100)
    food_position = (200, 200)
    snake_segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with segment
    
    result = collision.check_collision(snake_head, food_position, snake_segments)
    assert result == "self"


def test_game_initialization():
    """Test that Game can be initialized with default values."""
    game = Game()
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_game_restart():
    """Test that Game can be restarted properly."""
    game = Game()
    game.score = 50
    game.game_over = True
    
    # Restart the game
    game.restart_game()
    
    # Verify game state reset
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.get_head_position() == (400, 300)  # Center of screen
    # Food should be generated, so it shouldn't be marked as eaten
    assert game.food.is_eaten is False


def test_snake_direction_change():
    """Test that Snake changes direction correctly."""
    snake = Snake()
    initial_direction = snake.direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)
    
    # Change direction to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)


def test_snake_reset():
    """Test that Snake resets properly."""
    snake = Snake()
    snake.grow()
    snake.move()
    
    # Store original state
    original_segments = snake.get_all_segments()
    
    # Reset snake
    snake.reset()
    
    # Verify reset
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)
    assert snake.grow_pending == 0
    assert len(snake.get_all_segments()) == 1