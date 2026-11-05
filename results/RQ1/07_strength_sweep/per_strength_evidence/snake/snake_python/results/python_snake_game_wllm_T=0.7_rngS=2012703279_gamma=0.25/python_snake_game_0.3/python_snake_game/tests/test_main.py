"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    initial_position = (100, 100)
    
    # Act
    game = Game(grid_size, initial_position)
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_size == grid_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    snake = Snake((10, 10))
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (11, 10)  # Should move right by default
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    snake = Snake((10, 10))
    
    # Act
    snake.grow()
    snake.move()
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown
    assert snake.head == (11, 10)  # Head moved


def test_food_generation():
    """Test that food is generated at valid positions."""
    # Arrange
    food = Food((20, 20))
    
    # Act
    initial_position = food.position
    food._generate_food()
    
    # Assert
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20
    assert food.position != initial_position


def test_collision_detection():
    """Test collision detection functionality."""
    # Arrange
    collision = Collision((20, 20))
    snake_segments = [(5, 5), (4, 5), (3, 5)]
    snake_head = (5, 5)  # Collides with itself
    food_position = (10, 10)
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is True
    assert result["boundary_collision"] is False
    assert result["food_collision"] is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision((10, 10))
    snake_head = (-1, 5)  # Outside left boundary
    snake_segments = [(0, 5)]
    food_position = (10, 10)
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is False
    assert result["boundary_collision"] is True
    assert result["food_collision"] is False


def test_food_collision():
    """Test food collision detection."""
    # Arrange
    collision = Collision((20, 20))
    snake_head = (5, 5)
    snake_segments = [(5, 5)]
    food_position = (5, 5)  # Same position as snake head
    
    # Act
    result = collision.check_collision(snake_head, snake_segments, food_position)
    
    # Assert
    assert result["self_collision"] is False
    assert result["boundary_collision"] is False
    assert result["food_collision"] is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_pygame_event_get, 
                  mock_pygame_clock, mock_pygame_display_mode, 
                  mock_pygame_init):
    """Test that the game can run without errors."""
    # Arrange
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_pygame_display_mode.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    
    # Act
    game = Game()
    result = game.run_game()
    
    # Assert
    assert result == "quit"
    mock_pygame_init.assert_called_once()
    mock_pygame_quit.assert_called_once()