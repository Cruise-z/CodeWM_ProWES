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
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_segments = snake.get_all_segments()
    snake.move()
    new_segments = snake.get_all_segments()
    
    # Assert
    assert len(new_segments) == len(original_segments)
    assert new_segments[0] == (120, 100)  # Head should move right
    assert new_segments[1] == initial_position  # Body follows


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_length = len(snake.get_all_segments())
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == original_length + 1
    assert snake.get_all_segments()[-1] == initial_position


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert original_position != new_position
    # Check that position is within valid grid bounds
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test boundary collision - snake head at boundary
    snake_at_boundary = Snake((0, 0), segment_size)
    assert collision.check_boundary_collision(snake_at_boundary) == True
    
    # Test boundary collision - snake head inside boundary
    snake_inside = Snake((100, 100), segment_size)
    assert collision.check_boundary_collision(snake_inside) == False
    
    # Test self collision - snake with no self collision
    snake_no_self_collision = Snake((100, 100), segment_size)
    assert collision.check_self_collision(snake_no_self_collision) == False
    
    # Test self collision - snake with self collision (head at position of body)
    snake_self_collision = Snake((100, 100), segment_size)
    snake_self_collision.grow()  # Make snake longer
    snake_self_collision.move()  # Move head to body position
    assert collision.check_self_collision(snake_self_collision) == True


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test boundary collision triggers game over
    snake_boundary = Snake((0, 0), segment_size)
    assert collision.check_game_over(snake_boundary) == True
    
    # Test self collision triggers game over
    snake_self = Snake((100, 100), segment_size)
    snake_self.grow()
    snake_self.move()
    assert collision.check_game_over(snake_self) == True
    
    # Test normal snake doesn't trigger game over
    snake_normal = Snake((100, 100), segment_size)
    assert collision.check_game_over(snake_normal) == False


def test_food_collision():
    """Test that food collision is detected correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Test case 1: Snake head at same position as food
    snake = Snake((100, 100), segment_size)
    food = Food()
    food.position = (100, 100)  # Same position as snake head
    
    # Act
    result = collision.check_food_collision(snake, food)
    
    # Assert
    assert result == True
    
    # Test case 2: Snake head not at same position as food
    snake = Snake((100, 100), segment_size)
    food = Food()
    food.position = (120, 100)  # Different position
    
    # Act
    result = collision.check_food_collision(snake, food)
    
    # Assert
    assert result == False