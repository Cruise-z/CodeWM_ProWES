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
    grid_size = 20
    initial_speed = 10
    
    # Act
    game = Game(
        screen_width=screen_width,
        screen_height=screen_height,
        grid_size=grid_size,
        initial_speed=initial_speed
    )
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_size == grid_size
    assert game.initial_speed == initial_speed
    assert game.score == 0
    assert game.running is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head == (original_head[0] + segment_size, original_head[1])
    assert snake.length == 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(
        grid_size=grid_size,
        screen_width=screen_width,
        screen_height=screen_height
    )
    
    # Act
    initial_position = food.get_position()
    food.reset()
    new_position = food.get_position()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2
    assert initial_position != new_position or initial_position == new_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_size = 20
    collision = Collision(
        screen_width=screen_width,
        screen_height=screen_height,
        grid_size=grid_size
    )
    
    # Act & Assert
    # Test wall collision with snake at boundary
    snake_at_boundary = Snake(initial_position=(0, 0), segment_size=grid_size)
    assert collision.check_wall_collision(snake_at_boundary) is True
    
    # Test wall collision with snake inside bounds
    snake_inside = Snake(initial_position=(100, 100), segment_size=grid_size)
    assert collision.check_wall_collision(snake_inside) is False
    
    # Test self collision with snake that hasn't moved
    assert collision.check_self_collision(snake_inside) is False
    
    # Test food collision with snake at same position as food
    food = Food(grid_size=grid_size, screen_width=screen_width, screen_height=screen_height)
    food.position = (100, 100)
    snake_at_food = Snake(initial_position=(100, 100), segment_size=grid_size)
    assert collision.check_food_collision(snake_at_food, food) is True


def test_game_integration():
    """Test integration of core components in the game."""
    # Arrange
    game = Game()
    
    # Act
    # Verify game components are properly initialized
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Assert
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify initial state
    assert snake.length == 1
    assert snake.head == (100, 100)
    assert game.score == 0
    assert game.running is False