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
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert isinstance(game, Game)


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange & Act
    snake = Snake(initial_position=(100, 100))
    
    # Assert
    assert snake is not None
    assert isinstance(snake, Snake)
    assert snake.get_head_position() == (100, 100)


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange & Act
    food = Food(grid_width=40, grid_height=30)
    
    # Assert
    assert food is not None
    assert isinstance(food, Food)
    assert isinstance(food.get_position(), tuple)


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange & Act
    collision = Collision(grid_width=40, grid_height=30)
    
    # Assert
    assert collision is not None
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    
    # Act
    initial_position = snake.get_head_position()
    snake.move()
    new_position = snake.get_head_position()
    
    # Assert
    assert initial_position != new_position
    assert new_position == (120, 100)  # Moving right by segment size (20)


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    initial_segments = snake.get_segments()
    
    # Act
    snake.grow()
    new_segments = snake.get_segments()
    
    # Assert
    assert len(new_segments) == len(initial_segments) + 1
    assert new_segments[-1] == initial_segments[-1]


def test_food_generation():
    """Test that food can be generated at a new position."""
    # Arrange
    food = Food(grid_width=40, grid_height=30)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert initial_position != new_position


def test_collision_detection():
    """Test that collision detection works for snake-food."""
    # Arrange
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_width=40, grid_height=30)
    # Position food at the same location as snake head
    food._position = (100, 100)
    collision = Collision(grid_width=40, grid_height=30)
    
    # Act
    result = collision.check_snake_food_collision(snake, food)
    
    # Assert
    assert result is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game."""
    # Arrange
    pygame.init()
    
    try:
        # Act
        game = Game(screen_width=800, screen_height=600)
        # Just verify we can create the game without errors
        assert game is not None
        
        # Verify that game components are properly initialized
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Assert
        assert True  # If we reach here, wiring is successful
        
    finally:
        pygame.quit()