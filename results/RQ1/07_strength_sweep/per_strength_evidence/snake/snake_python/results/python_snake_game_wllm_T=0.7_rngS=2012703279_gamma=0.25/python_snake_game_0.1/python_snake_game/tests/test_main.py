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
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    initial_position = (400, 300)
    
    # Act
    game = Game(screen_width, screen_height, segment_size, initial_position)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.running is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (400, 300)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head == (original_head[0] + segment_size, original_head[1])


def test_food_generation():
    """Test that food can be generated at valid positions."""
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
    assert 0 <= new_position[0] // segment_size < grid_width
    assert 0 <= new_position[1] // segment_size < grid_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test wall collision with snake at boundary
    snake_at_boundary = Snake((0, 300), segment_size)
    assert collision.check_wall_collision(snake_at_boundary) is True
    
    # Test wall collision with snake inside bounds
    snake_inside = Snake((400, 300), segment_size)
    assert collision.check_wall_collision(snake_inside) is False


def test_runtime_wiring():
    """Test that the main runtime components can be imported and used together."""
    # Arrange & Act
    try:
        # These imports should work without errors
        from python_snake_game import Game, Snake, Food, Collision
        game = Game()
        snake = Snake((400, 300))
        food = Food(40, 30)
        collision = Collision(800, 600)
        
        # Assert
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except ImportError as e:
        raise AssertionError(f"Import error in runtime wiring test: {e}")
    except Exception as e:
        raise AssertionError(f"Error in runtime wiring test: {e}")


def test_core_rule_basic_functionality():
    """Test one small core rule: snake growth when eating food."""
    # Arrange
    game = Game()
    initial_segments = len(game.snake.segments)
    
    # Simulate food collision
    # We'll directly manipulate the snake to test growth
    game.snake.move()
    game.snake.grow()
    
    # Act
    final_segments = len(game.snake.segments)
    
    # Assert
    assert final_segments == initial_segments + 1