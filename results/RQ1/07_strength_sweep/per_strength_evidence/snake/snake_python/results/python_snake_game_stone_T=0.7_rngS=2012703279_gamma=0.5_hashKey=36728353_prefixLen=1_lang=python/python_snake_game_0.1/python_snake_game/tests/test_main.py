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
    game = Game()
    
    # Act & Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert
    assert snake is not None
    assert snake.segment_size == segment_size
    assert snake.segments[0] == initial_position
    assert snake.direction == (segment_size, 0)  # Moving right by default


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert food is not None
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert collision is not None
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert new_head == (120, 100)  # Should have moved right by 20 pixels
    assert len(snake.get_all_segments()) == 1  # Length should remain 1


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_length = len(snake.get_all_segments())
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.get_all_segments()[-1] == (100, 100)  # New segment at tail


def test_food_generation():
    """Test that food can be generated at a valid position."""
    # Arrange
    food = Food(20, 15, 20)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert new_position != initial_position  # Should be different position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_boundary_collision_detection():
    """Test that boundary collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    # Position just outside the boundary
    outside_position = (-20, 100)
    
    # Act
    result = collision.check_boundary_collision(outside_position)
    
    # Assert
    assert result is True


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    # Create a snake with a self-collision scenario
    segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    
    # Act
    result = collision.check_self_collision(segments)
    
    # Assert
    assert result is True


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    result = collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True


def test_game_loop_basic_functionality():
    """Test basic game loop functionality without UI dependencies."""
    # Arrange
    game = Game(screen_width=400, screen_height=300, grid_width=10, grid_height=7)
    
    # Act & Assert - Just verify the game can be created and has correct attributes
    assert game is not None
    assert game.screen_width == 400
    assert game.screen_height == 300
    assert game.grid_width == 10
    assert game.grid_height == 7
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)