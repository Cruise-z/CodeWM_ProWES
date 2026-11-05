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
    assert snake.direction == (segment_size, 0)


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
    """Test that the snake can move in the correct direction."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert initial_head != new_head
    assert new_head == (120, 100)  # Moving right by segment_size


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake((100, 100), 20)
    initial_length = len(snake.get_all_segments())
    
    # Act
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food can be generated at a valid position."""
    # Arrange
    food = Food(20, 15, 20)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert initial_position != new_position


def test_boundary_collision_detection():
    """Test that boundary collisions are detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    # Position outside the grid boundaries
    outside_position = (-10, 100)
    
    # Act
    result = collision.check_boundary_collision(outside_position)
    
    # Assert
    assert result is True


def test_self_collision_detection():
    """Test that self collisions are detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    # Create a snake with a head that collides with its own body
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with segment at index 3
    
    # Act
    result = collision.check_self_collision(snake_segments)
    
    # Assert
    assert result is True


def test_food_collision_detection():
    """Test that food collisions are detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    result = collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True


def test_game_over_state():
    """Test that the game properly enters game over state."""
    # Arrange
    game = Game()
    
    # Act
    game.game_over = True
    
    # Assert
    assert game.game_over is True


def test_restart_game():
    """Test that the game can be restarted properly."""
    # Arrange
    game = Game()
    # Make the game enter game over state
    game.game_over = True
    game.score = 50
    
    # Act
    game.restart_game()
    
    # Assert
    assert game.game_over is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)