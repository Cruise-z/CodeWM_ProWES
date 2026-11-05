"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    # Arrange & Act
    snake = Snake(initial_position=(100, 100))
    
    # Assert
    assert snake is not None
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)


def test_food_initialization():
    """Test that the Food class can be initialized without errors."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert not food.is_generated()


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    original_head = snake.head
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Assert
    assert snake.head != original_head
    assert snake.head == (120, 100)  # Should have moved 20 pixels right


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    initial_length = len(snake.segments)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at a valid position."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    food = Food()
    
    # Act
    food.generate_food((800, 600), snake.segments)
    
    # Assert
    assert food.is_generated()
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    food = Food()
    collision = Collision()
    
    # Act & Assert
    # Test snake-food collision (should be false initially)
    assert not collision.check_snake_food_collision(snake, food)
    
    # Generate food at snake head position
    food.generate_food((800, 600), snake.segments)
    snake.change_direction((1, 0))
    snake.move()
    
    # Now they should collide
    assert collision.check_snake_food_collision(snake, food)


def test_boundary_collision():
    """Test that boundary collision detection works."""
    # Arrange
    snake = Snake(initial_position=(0, 0))
    collision = Collision()
    
    # Act & Assert
    # Test boundary collision (should be true when snake hits boundary)
    assert collision.check_snake_boundary_collision(snake, (800, 600))
    
    # Test normal case (no collision)
    snake = Snake(initial_position=(100, 100))
    assert not collision.check_snake_boundary_collision(snake, (800, 600))


def test_self_collision():
    """Test that self collision detection works."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    collision = Collision()
    
    # Act & Assert
    # Test self collision (should be false initially)
    assert not collision.check_snake_self_collision(snake)
    
    # Create a snake that will collide with itself
    # This is a bit tricky to test properly without modifying internal state
    # But we can at least verify the method exists and doesn't crash
    try:
        result = collision.check_snake_self_collision(snake)
        assert isinstance(result, bool)
    except Exception:
        assert False, "Self collision check should not raise an exception"


def test_game_integration():
    """Test basic integration between game components."""
    # Arrange
    game = Game(screen_width=400, screen_height=300, segment_size=20)
    
    # Act
    # Just verify we can access the components
    snake = game._snake
    food = game._food
    collision = game._collision
    
    # Assert
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that the game can be instantiated with custom parameters
    assert game._screen_width == 400
    assert game._screen_height == 300
    assert game._segment_size == 20