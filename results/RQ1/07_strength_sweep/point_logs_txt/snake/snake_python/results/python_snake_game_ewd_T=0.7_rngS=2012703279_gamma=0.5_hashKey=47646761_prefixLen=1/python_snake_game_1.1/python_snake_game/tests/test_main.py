"""
Automated test file for the Python Snake Game protocol.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    # Arrange & Act
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Assert
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 0
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    # Arrange & Act
    food = Food(grid_width=40, grid_height=30)
    
    # Assert
    assert food is not None
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    assert food.is_eaten() is True


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Arrange & Act
    collision = Collision(screen_width=800, screen_height=600)
    
    # Assert
    assert collision is not None
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake can move correctly."""
    # Arrange
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = (120, 100)  # Moving right by segment_size (20)
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    # Arrange
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_segments()) == 2
    assert snake.head == initial_pos
    assert snake.body[0] == initial_pos  # Tail should be at initial position


def test_food_generation():
    """Test that Food can generate food at valid positions."""
    # Arrange
    food = Food(grid_width=40, grid_height=30)
    snake_segments = [(100, 100), (80, 100)]
    
    # Act
    food.generate_food(snake_segments)
    
    # Assert
    assert food.is_eaten() is False
    assert food.get_position() is not None
    # Verify food position is not on snake
    assert food.get_position() not in snake_segments


def test_collision_detection():
    """Test that Collision can detect basic collisions."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600)
    snake_head = (100, 100)
    snake_segments = [(100, 100), (80, 100)]
    food_position = (200, 200)
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is True  # Head collides with body
    assert result["boundary_collision"] is False  # Not at boundary
    assert result["food_collision"] is False  # Not eating food


def test_boundary_collision():
    """Test that Collision detects boundary collisions."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600)
    snake_head = (-10, 100)  # Out of left boundary
    snake_segments = [(100, 100), (80, 100)]
    food_position = (200, 200)
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is False
    assert result["boundary_collision"] is True  # Head collides with boundary
    assert result["food_collision"] is False


def test_food_collision():
    """Test that Collision detects food collisions."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600)
    snake_head = (200, 200)  # Same position as food
    snake_segments = [(100, 100), (80, 100)]
    food_position = (200, 200)
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is False
    assert result["boundary_collision"] is False
    assert result["food_collision"] is True  # Head eats food


def test_game_integration():
    """Test integration between core game components."""
    # Arrange
    game = Game()
    
    # Act & Assert
    # Test that game can be initialized and components exist
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Test initial snake state
    assert game.snake.head == (400, 300)  # Center of screen with default segment size
    
    # Test initial food state
    assert game.food.is_eaten() is True  # Food should be eaten initially
    
    # Test initial collision state
    assert game.collision.screen_width == 800
    assert game.collision.screen_height == 600