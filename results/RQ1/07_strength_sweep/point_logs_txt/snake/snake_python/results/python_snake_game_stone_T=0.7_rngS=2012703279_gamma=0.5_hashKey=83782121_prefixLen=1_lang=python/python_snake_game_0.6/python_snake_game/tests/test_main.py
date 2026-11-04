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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    # Arrange & Act
    snake = Snake(initial_position=(100, 100))
    
    # Assert
    assert snake is not None
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    # Arrange & Act
    food = Food(grid_size=(40, 30))
    
    # Assert
    assert food is not None
    assert hasattr(food, '_position')
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake_head = (100, 100)
    food_position = (100, 100)
    segment_size = 20
    boundaries = (800, 600)
    
    # Act & Assert
    # Test food collision
    assert Collision.check_food_collision(snake_head, food_position, segment_size) == True
    
    # Test boundary collision (inside)
    assert Collision.check_boundary_collision((100, 100), boundaries) == False
    
    # Test boundary collision (outside)
    assert Collision.check_boundary_collision((-10, 100), boundaries) == True
    assert Collision.check_boundary_collision((810, 100), boundaries) == True
    assert Collision.check_boundary_collision((100, -10), boundaries) == True
    assert Collision.check_boundary_collision((100, 610), boundaries) == True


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
    # Should move right by default
    assert new_head[0] == original_head[0] + 20
    assert new_head[1] == original_head[1]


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


def test_snake_direction_change():
    """Test snake direction changing functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    initial_direction = snake._direction
    
    # Act
    snake.change_direction((0, -1))  # Up
    snake.move()
    
    # Assert
    # Direction should have changed
    assert snake._direction != initial_direction
    # Head should move up
    assert snake.head[1] < 100


def test_food_generation():
    """Test food generation functionality."""
    # Arrange
    food = Food(grid_size=(40, 30))
    snake_segments = [(100, 100)]
    
    # Act
    old_position = food.position
    food.generate_food(snake_segments)
    new_position = food.position
    
    # Assert
    # Position should have changed
    assert new_position != old_position
    # New position should not overlap with snake
    assert new_position not in snake_segments


def test_runtime_wiring():
    """Test that all core modules can be imported and used together."""
    # Arrange & Act & Assert
    try:
        # These imports should work without error
        from python_snake_game.game import Game
        from python_snake_game.snake import Snake
        from python_snake_game.food import Food
        from python_snake_game.collision import Collision
        
        # Create instances
        game = Game()
        snake = Snake(initial_position=(100, 100))
        food = Food(grid_size=(40, 30))
        collision = Collision()
        
        # Verify they can be instantiated
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed: {e}")