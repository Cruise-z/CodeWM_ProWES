"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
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
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_segments = [(6, 5)]  # Should have moved right
    assert snake.segments == expected_segments


def test_food_generation():
    """Test that food is generated at a random position."""
    # Arrange
    grid_size = (10, 10)
    food = Food(grid_size)
    
    # Act
    original_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert original_position != new_position
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    grid_size = (10, 10)
    collision = Collision(grid_size)
    snake = Snake((5, 5))
    
    # Act & Assert
    # Test wall collision
    assert collision.check_wall_collision((-1, 5)) == True
    assert collision.check_wall_collision((10, 5)) == True
    assert collision.check_wall_collision((5, -1)) == True
    assert collision.check_wall_collision((5, 10)) == True
    assert collision.check_wall_collision((5, 5)) == False
    
    # Test self collision
    snake.grow()
    snake.move()
    assert collision.check_self_collision(snake) == False  # No self collision yet
    
    # Test food collision
    food = Food(grid_size)
    food._position = (6, 5)  # Place food where snake head is
    assert collision.check_food_collision(snake, food) == True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game()
    
    # Act & Assert
    # Test wall collision
    game._snake = Snake((0, 0))
    game._snake.change_direction((-1, 0))  # Move left from edge
    game._update_game_state()
    assert game._game_over == True
    
    # Reset game state for next test
    game._game_over = False
    
    # Test self collision
    game._snake = Snake((5, 5))
    game._snake.grow()
    game._snake.move()  # This should cause self collision
    game._update_game_state()
    assert game._game_over == True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_run_game(mock_pygame_quit, mock_flip, mock_set_mode, mock_init):
    """Test that the game runs without errors."""
    # Arrange
    game = Game()
    
    # Mock pygame functions to avoid actual rendering
    mock_set_mode.return_value = MagicMock()
    mock_init.return_value = None
    mock_pygame_quit.return_value = None
    mock_flip.return_value = None
    
    # Act
    result = game.run_game()
    
    # Assert
    assert result in ["game_over", "quit"]
    mock_init.assert_called_once()
    mock_set_mode.assert_called_once()
    mock_pygame_quit.assert_called_once()