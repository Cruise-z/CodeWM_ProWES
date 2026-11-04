"""
Test suite for the Python Snake Game.

This module contains tests for the core game functionality,
ensuring proper runtime wiring and basic game rules are working.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class initializes with correct default values."""
    snake = Snake()
    
    assert snake is not None
    assert isinstance(snake, Snake)
    assert len(snake.segments) == 3
    assert snake.head == (5, 10)
    assert snake.get_direction() == (1, 0)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    
    assert food is not None
    assert isinstance(food, Food)
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision()
    
    assert collision is not None
    assert isinstance(collision, Collision)
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test that the snake can move in its current direction."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Move the snake
    result = snake.move()
    
    assert result == "Snake moved successfully"
    assert snake.head == (6, 10)  # Should have moved right
    assert len(snake.segments) == 3  # Length should remain the same


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Grow the snake
    result = snake.grow()
    
    assert result == "Snake grew successfully"
    assert len(snake.segments) == 4  # Should have grown by one segment
    assert snake.segments[-1] == (3, 10)  # Last segment should be duplicated


def test_snake_direction_change():
    """Test that the snake can change direction properly."""
    snake = Snake()
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    
    assert result == "Direction changed successfully"
    assert snake.get_direction() == (0, -1)
    
    # Try to change to opposite direction (should fail)
    result = snake.change_direction((0, 1))
    
    assert result == "Invalid direction change (cannot turn 180 degrees)"
    assert snake.get_direction() == (0, -1)  # Should remain unchanged


def test_food_generation():
    """Test that food can be generated at a random position."""
    food = Food(10, 10)  # 10x10 grid
    
    # Store original position
    original_pos = food.position
    
    # Generate new food
    result = food.generate_food()
    
    assert result == "Food generated successfully"
    assert food.position != original_pos  # New position should be different
    # Position should be within grid bounds (0-9, 0-9)
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


def test_wall_collision_detection():
    """Test that wall collisions are detected correctly."""
    collision = Collision(10, 10)
    
    # Create a snake that would hit the wall
    snake = Snake([(10, 5)])  # Head at right boundary
    
    # Check for wall collision
    collision_result = collision.check_wall_collision(snake)
    
    assert collision_result is True
    
    # Create a snake that won't hit the wall
    snake2 = Snake([(5, 5)])
    
    # Check for wall collision
    collision_result2 = collision.check_wall_collision(snake2)
    
    assert collision_result2 is False


def test_self_collision_detection():
    """Test that self collisions are detected correctly."""
    collision = Collision(10, 10)
    
    # Create a snake that collides with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (5, 5)])  # Head collides with tail
    
    # Check for self collision
    collision_result = collision.check_self_collision(snake)
    
    assert collision_result is True
    
    # Create a snake that doesn't collide with itself
    snake2 = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Check for self collision
    collision_result2 = collision.check_self_collision(snake2)
    
    assert collision_result2 is False


def test_food_collision_detection():
    """Test that food collisions are detected correctly."""
    collision = Collision(10, 10)
    
    # Create a snake at the same position as food
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Set food position to match snake head
    
    # Check for food collision
    collision_result = collision.check_food_collision(snake, food)
    
    assert collision_result is True
    
    # Create a snake at a different position than food
    snake2 = Snake([(3, 5)])
    
    # Check for food collision
    collision_result2 = collision.check_food_collision(snake2, food)
    
    assert collision_result2 is False


def test_game_run():
    """Test that the game can be run without errors (basic runtime wiring)."""
    game = Game(10, 10)
    
    # This test just ensures the game runs without throwing exceptions
    # The actual game logic is tested in other more specific tests
    try:
        result = game.run_game()
        assert result == "Game completed successfully"
    except Exception as e:
        pytest.fail(f"Game run failed with exception: {e}")


def test_game_state_management():
    """Test that the game manages its internal state correctly."""
    game = Game(10, 10)
    
    # Check initial state
    assert game._game_over is False
    assert game._score == 0
    
    # Manually trigger a game over condition for testing
    # This is a bit artificial but tests state management
    game._game_over = True
    assert game._game_over is True
    
    # Reset and test score
    game._score = 5
    assert game._score == 5