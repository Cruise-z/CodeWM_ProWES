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
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert: Test initial direction
    assert snake.direction == (1, 0)  # Should start moving right
    
    # Act: Move the snake
    snake.move()
    
    # Assert: Head should have moved one segment to the right
    expected_head = (120, 100)
    assert snake.head == expected_head
    
    # Act: Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    
    # Assert: Head should have moved one segment up
    expected_head = (120, 80)
    assert snake.head == expected_head


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    segment_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(segment_size)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # Act
    food.generate_food(screen_width, screen_height, snake_segments)
    
    # Assert
    assert food.is_eaten() is False
    assert food.position not in snake_segments
    assert 0 <= food.position[0] < screen_width
    assert 0 <= food.position[1] < screen_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision()
    snake = Snake((100, 100))
    food = Food()
    food.position = (120, 100)  # Position where snake head won't collide
    
    # Act & Assert: No collision between snake head and food
    assert collision.check_snake_food_collision(snake, food) is False
    
    # Act: Make food position match snake head
    food.position = (100, 100)
    
    # Assert: Now there should be a collision
    assert collision.check_snake_food_collision(snake, food) is True


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision()
    segment_size = 20
    screen_width = 800
    screen_height = 600
    
    # Create a snake near the boundary
    snake = Snake((0, 100))  # Head at left edge
    snake.direction = (-1, 0)  # Moving left
    
    # Act & Assert: Should detect boundary collision
    assert collision.check_snake_boundary_collision(snake, screen_width, screen_height) is True
    
    # Arrange: Snake at valid position
    snake = Snake((100, 100))
    
    # Act & Assert: Should not detect boundary collision
    assert collision.check_snake_boundary_collision(snake, screen_width, screen_height) is False


def test_self_collision():
    """Test snake self-collision detection."""
    # Arrange
    collision = Collision()
    snake = Snake((100, 100))
    
    # Add some segments to the snake
    snake._segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    
    # Act & Assert: No self collision when head doesn't hit body
    assert collision.check_snake_self_collision(snake) is False
    
    # Arrange: Make head collide with body
    snake._segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with middle segment
    
    # Act & Assert: Should detect self collision
    assert collision.check_snake_self_collision(snake) is True


def test_game_run():
    """Test that the game can be run without errors (headless test)."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act & Assert: Should not raise exceptions
    try:
        # We don't actually run the full game loop here since it would require
        # pygame initialization and event handling, but we can at least verify
        # that the basic structure works
        assert game is not None
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
    except Exception as e:
        assert False, f"Game initialization failed with exception: {e}"