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
    grid_size = (20, 20)
    initial_position = (100, 100)
    
    # Act
    game = Game(grid_size, initial_position)
    
    # Assert
    assert game is not None
    assert game._grid_size == grid_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_body = snake.get_body()
    snake.move()
    new_body = snake.get_body()
    
    # Assert
    assert len(new_body) == len(original_body) + 1
    assert new_body[0] == (110, 100)  # Should have moved right


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food([])
    
    # Assert
    new_position = food.get_position()
    assert new_position != initial_position
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_collision_detection():
    """Test basic collision detection logic."""
    # Arrange
    grid_size = (20, 20)
    snake = Snake((5, 5))
    food = Food(grid_size)
    food._position = (5, 5)  # Place food at snake head
    
    # Act
    collision_result = Collision.check_collision(snake, food, grid_size)
    
    # Assert
    assert collision_result['snake_food_collision'] is True
    assert collision_result['snake_wall_collision'] is False
    assert collision_result['snake_self_collision'] is False


def test_game_over_conditions():
    """Test that game over conditions are detected properly."""
    # Arrange
    grid_size = (10, 10)
    snake = Snake((0, 0))
    food = Food(grid_size)
    
    # Act
    game_over = Collision.check_game_over(snake, food, grid_size)
    
    # Assert
    assert game_over is True  # Snake hits wall at (0,0) moving left


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # This test ensures the basic runtime wiring works
    try:
        # These imports should work without errors
        from python_snake_game import Game, Snake, Food, Collision
        
        # Instantiating the classes should work
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # All should be valid instances
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except Exception as e:
        pytest.fail(f"Runtime wiring failed with error: {e}")