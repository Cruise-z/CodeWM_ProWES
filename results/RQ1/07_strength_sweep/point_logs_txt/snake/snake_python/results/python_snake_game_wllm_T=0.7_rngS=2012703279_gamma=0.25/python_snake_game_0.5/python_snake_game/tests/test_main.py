"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    grid_size = (20, 20)
    initial_speed = 10
    
    # Act
    game = Game(grid_size, initial_speed)
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_size == grid_size
    assert game._initial_speed == initial_speed
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (11, 10)  # Should move right by default
    assert len(snake.segments) == 1


def test_food_generation():
    """Test that the Food class generates food at valid positions."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Act
    original_position = food.position
    food.generate_food([])
    
    # Assert
    assert food.position != original_position
    assert 0 <= food.position[0] < grid_size[0]
    assert 0 <= food.position[1] < grid_size[1]


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    # Arrange
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    # Test self collision
    snake_segments = [(5, 5), (4, 5), (3, 5), (5, 5)]  # Head collides with body
    result = collision.check_collision((5, 5), snake_segments, (10, 10))
    
    # Assert
    assert result['with_self'] is True
    assert result['with_boundary'] is False
    assert result['with_food'] is False


def test_game_wiring():
    """Test basic runtime wiring by creating game and calling methods."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Mock the game loop to exit immediately
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        mock_clock.return_value.tick.return_value = None
        
        # Act
        game = Game()
        result = game.run_game()
        
        # Assert
        assert result in ["game_over", "quit"]
        assert game.game_over is False  # Game should not be over in this test


def test_snake_growth():
    """Test that the Snake class can grow correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    snake.move()
    
    # Assert
    assert len(snake.segments) == 2  # Head + 1 segment due to growth
    assert snake.head == (11, 10)  # Should move right


def test_food_not_overlapping_with_snake():
    """Test that food generation avoids snake segments."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    snake_segments = [(5, 5), (6, 5), (7, 5)]
    
    # Act
    food.generate_food(snake_segments)
    
    # Assert
    assert food.position not in snake_segments
    assert 0 <= food.position[0] < grid_size[0]
    assert 0 <= food.position[1] < grid_size[1]


def test_boundary_collision():
    """Test that the Collision class detects boundary collisions."""
    # Arrange
    grid_size = (10, 10)
    collision = Collision(grid_size)
    
    # Test boundary collision
    snake_head = (-1, 5)  # Out of left boundary
    snake_segments = [(0, 5), (1, 5)]
    result = collision.check_collision(snake_head, snake_segments, (5, 5))
    
    # Assert
    assert result['with_self'] is False
    assert result['with_boundary'] is True
    assert result['with_food'] is False