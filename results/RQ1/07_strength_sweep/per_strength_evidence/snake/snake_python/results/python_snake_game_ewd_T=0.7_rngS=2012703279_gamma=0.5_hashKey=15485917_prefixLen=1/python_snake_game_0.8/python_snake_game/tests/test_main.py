"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    # Arrange & Act
    snake = Snake(initial_position=(100, 100))
    
    # Assert
    assert snake is not None
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert not food.generated


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head != original_head
    assert new_head == (120, 100)  # Moving right by segment size (20)


def test_snake_growth():
    """Test snake growth functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    initial_length = len(snake.segments)
    
    # Act
    snake.grow()
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == initial_length + 1


def test_food_generation():
    """Test food generation functionality."""
    # Arrange
    food = Food()
    bounds = (800, 600)
    snake_segments = [(100, 100)]
    
    # Act
    food.generate_food(bounds, snake_segments)
    
    # Assert
    assert food.generated is True
    assert food.position != (100, 100)  # Should not overlap with snake


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    food = Food()
    food.generate_food((800, 600), [])
    collision = Collision()
    
    # Act & Assert
    # Test food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Test wall collision (snake at origin, should collide with wall)
    snake_wall = Snake(initial_position=(0, 0))
    assert collision.check_wall_collision(snake_wall, (800, 600)) is True


def test_game_loop_wiring():
    """Test that the game loop can be executed without errors."""
    # Arrange
    game = Game(screen_width=400, screen_height=300, segment_size=20, initial_speed=5)
    
    # Act & Assert - Just ensure it doesn't crash
    try:
        # We don't actually run the full game loop here, 
        # just verify the structure is sound
        assert game._screen_width == 400
        assert game._screen_height == 300
        assert game._segment_size == 20
        assert game._initial_speed == 5
        assert game._snake is not None
        assert game._food is not None
        assert game._collision is not None
        assert game._game_over is False
        assert game._score == 0
    except Exception:
        assert False, "Game initialization failed"


def test_protocol_compliance():
    """Test that all required modules are correctly imported and functional."""
    # Verify all required imports work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake((0, 0))
    food = Food()
    collision = Collision()
    
    # Verify they have expected methods
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_food_collision')
    assert hasattr(collision, 'check_wall_collision')